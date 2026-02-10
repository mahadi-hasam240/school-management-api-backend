package com.business.tabligbd.madrasha.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaCreateRequest;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaUpdateRequest;
import com.business.tabligbd.madrasha.domain.dto.response.MadrashaResponse;
import com.business.tabligbd.madrasha.domain.entity.Madrasha;
import com.business.tabligbd.madrasha.mapper.MadrashaMapper;
import com.business.tabligbd.madrasha.repository.MadrashaRepository;
import com.business.tabligbd.madrasha.repository.MadrashaSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MadrashaService {

    private final MadrashaRepository madrashaRepository;

    public MadrashaService(MadrashaRepository madrashaRepository) {
        this.madrashaRepository = madrashaRepository;
    }

    @Transactional
    public MadrashaResponse create(MadrashaCreateRequest request) {
        Madrasha entity = MadrashaMapper.toEntity(request);
        Madrasha saved = madrashaRepository.save(entity);
        return MadrashaMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public MadrashaResponse getById(Long id) {
        Madrasha m = madrashaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Madrasha not found: " + id));
        return MadrashaMapper.toResponse(m);
    }

    @Transactional(readOnly = true)
    public Page<MadrashaResponse> search(String q, String districtId, Pageable pageable) {
        Specification<Madrasha> spec = MadrashaSpecification.buildSearchSpec(q, districtId);
        return madrashaRepository.findAll(spec, pageable).map(MadrashaMapper::toResponse);
    }

    @Transactional
    public MadrashaResponse update(Long id, MadrashaUpdateRequest request) {
        Madrasha m = madrashaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Madrasha not found: " + id));
        MadrashaMapper.updateEntity(m, request);
        Madrasha updated = madrashaRepository.save(m);
        return MadrashaMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!madrashaRepository.existsById(id)) {
            throw new NotFoundException("Madrasha not found: " + id);
        }
        madrashaRepository.deleteById(id);
    }
}
