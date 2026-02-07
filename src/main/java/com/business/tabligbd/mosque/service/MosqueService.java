package com.business.tabligbd.mosque.service;

import com.business.tabligbd.mosque.domain.dto.request.MosqueCreateRequest;
import com.business.tabligbd.mosque.domain.dto.response.MosqueResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.mapper.MosqueMapper;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MosqueService {

    private final MosqueRepository mosqueRepository;

    public MosqueService(MosqueRepository mosqueRepository) {
        this.mosqueRepository = mosqueRepository;
    }

    @Transactional
    public MosqueResponse create(MosqueCreateRequest request) {
        Mosque entity = MosqueMapper.toEntity(request);
        Mosque saved = mosqueRepository.save(entity);
        return MosqueMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public MosqueResponse getById(Long id) {
        Mosque m = mosqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + id));
        return MosqueMapper.toResponse(m);
    }

    @Transactional(readOnly = true)
    public Page<MosqueResponse> list(String q, String district, String city, Pageable pageable) {
        // Simple start: use repository.findAll(pageable)
        // Next step: add Specifications for q/district/city filtering
        return mosqueRepository.findAll(pageable).map(MosqueMapper::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!mosqueRepository.existsById(id)) {
            throw new EntityNotFoundException("Mosque not found: " + id);
        }
        mosqueRepository.deleteById(id);
    }
}

