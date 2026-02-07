package com.business.tabligbd.takaja.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.takaja.domain.dto.request.TakajaCreateRequest;
import com.business.tabligbd.takaja.domain.dto.request.TakajaUpdateRequest;
import com.business.tabligbd.takaja.domain.dto.response.TakajaResponse;
import com.business.tabligbd.takaja.domain.entity.Takaja;
import com.business.tabligbd.takaja.mapper.TakajaMapper;
import com.business.tabligbd.takaja.repository.TakajaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TakajaService {

    private final TakajaRepository takajaRepository;

    public TakajaService(TakajaRepository takajaRepository) {
        this.takajaRepository = takajaRepository;
    }

    @Transactional
    public TakajaResponse create(TakajaCreateRequest request) {
        Takaja entity = TakajaMapper.toEntity(request);
        Takaja saved = takajaRepository.save(entity);
        return TakajaMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public TakajaResponse getById(Long id) {
        Takaja t = takajaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Takaja not found: " + id));
        return TakajaMapper.toResponse(t);
    }

    @Transactional(readOnly = true)
    public Page<TakajaResponse> list(String q, String type, Pageable pageable) {
        // Simple implementation: use repository.findAll(pageable)
        // Future enhancement: add Specifications for q/type filtering
        return takajaRepository.findAll(pageable).map(TakajaMapper::toResponse);
    }

    @Transactional
    public TakajaResponse update(Long id, TakajaUpdateRequest request) {
        Takaja t = takajaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Takaja not found: " + id));
        TakajaMapper.updateEntity(t, request);
        Takaja updated = takajaRepository.save(t);
        return TakajaMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!takajaRepository.existsById(id)) {
            throw new NotFoundException("Takaja not found: " + id);
        }
        takajaRepository.deleteById(id);
    }
}
