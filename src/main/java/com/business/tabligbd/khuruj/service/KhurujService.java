package com.business.tabligbd.khuruj.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.khuruj.domain.dto.request.CreateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.request.UpdateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.response.KhurujResponse;
import com.business.tabligbd.khuruj.domain.entity.Khuruj;
import com.business.tabligbd.khuruj.domain.enums.KhurujType;
import com.business.tabligbd.khuruj.mapper.KhurujMapper;
import com.business.tabligbd.khuruj.repository.KhurujRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class KhurujService {

    private final KhurujRepository khurujRepository;

    @Transactional
    public KhurujResponse create(CreateKhurujRequest request) {
        Khuruj khuruj = KhurujMapper.toEntity(request);
        Khuruj saved = khurujRepository.save(khuruj);
        return KhurujMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public KhurujResponse getById(Long id) {
        Khuruj khuruj = khurujRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Khuruj not found: " + id));
        return KhurujMapper.toResponse(khuruj);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getAll(Pageable pageable) {
        return khurujRepository.findByOrderByCreatedAtDesc(pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByType(String typeValue, Pageable pageable) {
        KhurujType type = KhurujType.fromValue(typeValue);
        return khurujRepository.findByTypeOrderByDateDesc(type, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByDistrict(String district, Pageable pageable) {
        return khurujRepository.findByDistrictOrderByDateDesc(district, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByHalka(String halka, Pageable pageable) {
        return khurujRepository.findByHalkaOrderByDateDesc(halka, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByMosque(String mosjidId, Pageable pageable) {
        return khurujRepository.findByMosjidIdOrderByDateDesc(mosjidId, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByUser(String createdBy, Pageable pageable) {
        return khurujRepository.findByCreatedByOrderByCreatedAtDesc(createdBy, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByTypeAndDistrict(String typeValue, String district, Pageable pageable) {
        KhurujType type = KhurujType.fromValue(typeValue);
        return khurujRepository.findByTypeAndDistrictOrderByDateDesc(type, district, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByTypeAndHalka(String typeValue, String halka, Pageable pageable) {
        KhurujType type = KhurujType.fromValue(typeValue);
        return khurujRepository.findByTypeAndHalkaOrderByDateDesc(type, halka, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByDateRange(LocalDateTime from, LocalDateTime to, Pageable pageable) {
        return khurujRepository.findByDateBetweenOrderByDateDesc(from, to, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> getByTypeAndDateRange(
            String typeValue, LocalDateTime from, LocalDateTime to, Pageable pageable) {
        KhurujType type = KhurujType.fromValue(typeValue);
        return khurujRepository.findByTypeAndDateBetweenOrderByDateDesc(type, from, to, pageable)
                .map(KhurujMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<KhurujResponse> search(String keyword, String typeValue, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            if (typeValue != null && !typeValue.isEmpty()) {
                return getByType(typeValue, pageable);
            }
            return getAll(pageable);
        }

        if (typeValue != null && !typeValue.isEmpty()) {
            KhurujType type = KhurujType.fromValue(typeValue);
            return khurujRepository.searchKhurujByType(keyword.trim(), type, pageable)
                    .map(KhurujMapper::toResponse);
        } else {
            return khurujRepository.searchKhuruj(keyword.trim(), pageable)
                    .map(KhurujMapper::toResponse);
        }
    }

    @Transactional
    public KhurujResponse update(Long id, UpdateKhurujRequest request) {
        Khuruj khuruj = khurujRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Khuruj not found: " + id));

        KhurujMapper.updateEntity(khuruj, request);
        Khuruj updated = khurujRepository.save(khuruj);
        return KhurujMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!khurujRepository.existsById(id)) {
            throw new NotFoundException("Khuruj not found: " + id);
        }
        khurujRepository.deleteById(id);
    }
}
