package com.business.tabligbd.mosque.service;

import com.business.tabligbd.mosque.domain.dto.request.TablighInfoUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.TablighInfoResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosqueTabligInfo;
import com.business.tabligbd.mosque.mapper.TablighInfoMapper;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import com.business.tabligbd.mosque.repository.MosqueTabligInfoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MosqueTablighInfoService {

    private final MosqueRepository mosqueRepository;
    private final MosqueTabligInfoRepository tablighRepository;

    @Transactional(readOnly = true)
    public TablighInfoResponse get(Long mosqueId) {
        MosqueTabligInfo info = tablighRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Tabligh info not found for mosque: " + mosqueId));
        return TablighInfoMapper.toResponse(info);
    }

    @Transactional
    public TablighInfoResponse upsert(Long mosqueId, TablighInfoUpsertRequest req) {

        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + mosqueId));

        MosqueTabligInfo info = tablighRepository.findById(mosqueId)
                .orElseGet(() -> {
                    MosqueTabligInfo created = new MosqueTabligInfo();
                    created.setMosque(mosque); // @MapsId sets mosqueId
                    return created;
                });

        TablighInfoMapper.apply(info, req);

        MosqueTabligInfo saved = tablighRepository.save(info);
        return TablighInfoMapper.toResponse(saved);
    }

    @Transactional
    public void delete(Long mosqueId) {
        if (!tablighRepository.existsById(mosqueId)) {
            throw new EntityNotFoundException("Tabligh info not found for mosque: " + mosqueId);
        }
        tablighRepository.deleteById(mosqueId);
    }
}

