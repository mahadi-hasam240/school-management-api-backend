package com.business.tabligbd.mosque.service;

import com.business.tabligbd.mosque.domain.dto.request.FacilityCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.FacilityUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.FacilityResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosqueFacility;
import com.business.tabligbd.mosque.mapper.FacilityMapper;
import com.business.tabligbd.mosque.repository.MosqueFacilityRepository;
import com.business.tabligbd.mosque.repository.MosqueRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MosqueFacilityService {

    private final MosqueRepository mosqueRepository;
    private final MosqueFacilityRepository facilityRepository;

    @Transactional
    public FacilityResponse create(Long mosqueId, FacilityCreateRequest req) {
        Mosque mosque = mosqueRepository.findById(mosqueId)
                .orElseThrow(() -> new EntityNotFoundException("Mosque not found: " + mosqueId));

        MosqueFacility saved = facilityRepository.save(FacilityMapper.toEntity(mosque, req));
        return FacilityMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public FacilityResponse getById(Long mosqueId, Long facilityId) {
        MosqueFacility f = facilityRepository.findById(facilityId)
                .orElseThrow(() -> new EntityNotFoundException("Facility not found: " + facilityId));

        if (!f.getMosque().getId().equals(mosqueId)) {
            throw new EntityNotFoundException("Facility " + facilityId + " not found under mosque " + mosqueId);
        }

        return FacilityMapper.toResponse(f);
    }

    @Transactional(readOnly = true)
    public Page<FacilityResponse> list(Long mosqueId, Pageable pageable) {
        return facilityRepository.findByMosque_Id(mosqueId, pageable)
                .map(FacilityMapper::toResponse);
    }

    @Transactional
    public FacilityResponse update(Long mosqueId, Long facilityId, FacilityUpdateRequest req) {
        MosqueFacility f = facilityRepository.findById(facilityId)
                .orElseThrow(() -> new EntityNotFoundException("Facility not found: " + facilityId));

        if (!f.getMosque().getId().equals(mosqueId)) {
            throw new EntityNotFoundException("Facility " + facilityId + " not found under mosque " + mosqueId);
        }

        FacilityMapper.applyUpdate(f, req);
        return FacilityMapper.toResponse(f); // dirty checking updates it
    }

    @Transactional
    public void delete(Long mosqueId, Long facilityId) {
        if (!facilityRepository.existsByIdAndMosque_Id(facilityId, mosqueId)) {
            throw new EntityNotFoundException("Facility " + facilityId + " not found under mosque " + mosqueId);
        }
        facilityRepository.deleteById(facilityId);
    }
}

