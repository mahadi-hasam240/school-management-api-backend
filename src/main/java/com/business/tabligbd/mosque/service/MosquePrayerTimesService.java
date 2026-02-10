package com.business.tabligbd.mosque.service;

import com.business.tabligbd.mosque.domain.dto.request.PrayerTimesUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.PrayerTimesResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosquePrayerTimes;
import com.business.tabligbd.mosque.mapper.PrayerTimesMapper;
import com.business.tabligbd.mosque.repository.MosquePrayerTimesRepository;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MosquePrayerTimesService {

    private final MosqueRepository mosqueRepository;
    private final MosquePrayerTimesRepository prayerTimesRepository;

    @Transactional(readOnly = true)
    public PrayerTimesResponse get(Long mosqueId) {
        MosquePrayerTimes pt = prayerTimesRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Prayer times not found for mosque: " + mosqueId));
        return PrayerTimesMapper.toResponse(pt);
    }

    @Transactional
    public PrayerTimesResponse upsert(Long mosqueId, PrayerTimesUpsertRequest req) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + mosqueId));

        MosquePrayerTimes pt = prayerTimesRepository.findById(mosqueId)
                .orElseGet(() -> {
                    MosquePrayerTimes created = new MosquePrayerTimes();
                    created.setMosque(mosque);  // @MapsId will align mosqueId
                    // mosqueId will be set via MapsId
                    return created;
                });

        PrayerTimesMapper.apply(pt, req);

        MosquePrayerTimes saved = prayerTimesRepository.save(pt);
        return PrayerTimesMapper.toResponse(saved);
    }

    @Transactional
    public void delete(Long mosqueId) {
        if (!prayerTimesRepository.existsById(mosqueId)) {
            throw new EntityNotFoundException("Prayer times not found for mosque: " + mosqueId);
        }
        prayerTimesRepository.deleteById(mosqueId);
    }
}

