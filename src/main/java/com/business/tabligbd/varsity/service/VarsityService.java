package com.business.tabligbd.varsity.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.varsity.domain.dto.request.VarsityCreateRequest;
import com.business.tabligbd.varsity.domain.dto.request.VarsityUpdateRequest;
import com.business.tabligbd.varsity.domain.dto.response.VarsityResponse;
import com.business.tabligbd.varsity.domain.entity.Varsity;
import com.business.tabligbd.varsity.mapper.VarsityMapper;
import com.business.tabligbd.varsity.repository.VarsityRepository;
import com.business.tabligbd.varsity.repository.VarsitySpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VarsityService {

    private final VarsityRepository varsityRepository;

    public VarsityService(VarsityRepository varsityRepository) {
        this.varsityRepository = varsityRepository;
    }

    @Transactional
    public VarsityResponse create(VarsityCreateRequest request) {
        Varsity entity = VarsityMapper.toEntity(request);
        Varsity saved = varsityRepository.save(entity);
        return VarsityMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public VarsityResponse getById(Long id) {
        Varsity v = varsityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Varsity not found: " + id));
        return VarsityMapper.toResponse(v);
    }

    @Transactional(readOnly = true)
    public Page<VarsityResponse> search(String q, String districtId, Pageable pageable) {
        Specification<Varsity> spec = VarsitySpecification.buildSearchSpec(q, districtId);
        return varsityRepository.findAll(spec, pageable).map(VarsityMapper::toResponse);
    }

    @Transactional
    public VarsityResponse update(Long id, VarsityUpdateRequest request) {
        Varsity v = varsityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Varsity not found: " + id));
        VarsityMapper.updateEntity(v, request);
        Varsity updated = varsityRepository.save(v);
        return VarsityMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!varsityRepository.existsById(id)) {
            throw new NotFoundException("Varsity not found: " + id);
        }
        varsityRepository.deleteById(id);
    }
}
