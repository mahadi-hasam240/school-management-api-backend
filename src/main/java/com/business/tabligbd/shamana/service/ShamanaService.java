package com.business.tabligbd.shamana.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaCreateRequest;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaUpdateRequest;
import com.business.tabligbd.shamana.domain.dto.response.ShamanaResponse;
import com.business.tabligbd.shamana.domain.entity.Shamana;
import com.business.tabligbd.shamana.mapper.ShamanaMapper;
import com.business.tabligbd.shamana.repository.ShamanaRepository;
import com.business.tabligbd.shamana.repository.ShamanaSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShamanaService {

    private final ShamanaRepository shamanaRepository;

    public ShamanaService(ShamanaRepository shamanaRepository) {
        this.shamanaRepository = shamanaRepository;
    }

    @Transactional
    public ShamanaResponse create(ShamanaCreateRequest request) {
        Shamana entity = ShamanaMapper.toEntity(request);
        Shamana saved = shamanaRepository.save(entity);
        return ShamanaMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public ShamanaResponse getById(Long id) {
        Shamana s = shamanaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana not found: " + id));
        return ShamanaMapper.toResponse(s);
    }

    @Transactional(readOnly = true)
    public Page<ShamanaResponse> search(String q, Boolean available, Pageable pageable) {
        Specification<Shamana> spec = ShamanaSpecification.buildSearchSpec(q, available);
        return shamanaRepository.findAll(spec, pageable).map(ShamanaMapper::toResponse);
    }

    @Transactional
    public ShamanaResponse update(Long id, ShamanaUpdateRequest request) {
        Shamana s = shamanaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana not found: " + id));
        ShamanaMapper.updateEntity(s, request);
        Shamana updated = shamanaRepository.save(s);
        return ShamanaMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!shamanaRepository.existsById(id)) {
            throw new NotFoundException("Shamana not found: " + id);
        }
        shamanaRepository.deleteById(id);
    }
}
