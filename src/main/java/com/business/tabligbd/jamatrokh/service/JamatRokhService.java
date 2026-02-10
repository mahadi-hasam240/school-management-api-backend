package com.business.tabligbd.jamatrokh.service;

import com.business.tabligbd.common.exceptions.BadRequestException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.jamatrokh.domain.dto.request.CreateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.request.UpdateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.response.JamatRokhResponse;
import com.business.tabligbd.jamatrokh.domain.entity.JamatRokh;
import com.business.tabligbd.jamatrokh.domain.enums.JamatRokhStatus;
import com.business.tabligbd.jamatrokh.mapper.JamatRokhMapper;
import com.business.tabligbd.jamatrokh.repository.JamatRokhRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JamatRokhService {

    private final JamatRokhRepository jamatRokhRepository;

    @Transactional
    public JamatRokhResponse create(CreateJamatRokhRequest request) {
        // Validate source and destination are different
        if (request.fromMasjidId().equals(request.toMasjidId())) {
            throw new BadRequestException("Source and destination mosques must be different");
        }

        // Validate number of people matches people names array length
        if (request.numberOfPeople() != request.peopleNames().length) {
            throw new BadRequestException(
                    "Number of people (" + request.numberOfPeople() + 
                    ") must match the number of names provided (" + request.peopleNames().length + ")");
        }

        JamatRokh jamatRokh = JamatRokhMapper.toEntity(request);
        JamatRokh saved = jamatRokhRepository.save(jamatRokh);
        return JamatRokhMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public JamatRokhResponse getById(Long id) {
        JamatRokh jamatRokh = jamatRokhRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jamat Rokh request not found: " + id));
        return JamatRokhMapper.toResponse(jamatRokh);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getAll(Pageable pageable) {
        return jamatRokhRepository.findByOrderByCreatedAtDesc(pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByUser(String requestedBy, Pageable pageable) {
        return jamatRokhRepository.findByRequestedByOrderByCreatedAtDesc(requestedBy, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByStatus(String statusValue, Pageable pageable) {
        JamatRokhStatus status = JamatRokhStatus.fromValue(statusValue);
        return jamatRokhRepository.findByStatusOrderByCreatedAtDesc(status, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByStatusAndUser(String statusValue, String requestedBy, Pageable pageable) {
        JamatRokhStatus status = JamatRokhStatus.fromValue(statusValue);
        return jamatRokhRepository.findByStatusAndRequestedByOrderByCreatedAtDesc(status, requestedBy, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByFromMosque(String fromMasjidId, Pageable pageable) {
        return jamatRokhRepository.findByFromMasjidIdOrderByCreatedAtDesc(fromMasjidId, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByToMosque(String toMasjidId, Pageable pageable) {
        return jamatRokhRepository.findByToMasjidIdOrderByCreatedAtDesc(toMasjidId, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> getByDistrict(String district, Pageable pageable) {
        return jamatRokhRepository.findByDistrict(district, pageable)
                .map(JamatRokhMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<JamatRokhResponse> search(String keyword, String statusValue, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            if (statusValue != null && !statusValue.isEmpty()) {
                return getByStatus(statusValue, pageable);
            }
            return getAll(pageable);
        }

        if (statusValue != null && !statusValue.isEmpty()) {
            JamatRokhStatus status = JamatRokhStatus.fromValue(statusValue);
            return jamatRokhRepository.searchJamatRokhByStatus(keyword.trim(), status, pageable)
                    .map(JamatRokhMapper::toResponse);
        } else {
            return jamatRokhRepository.searchJamatRokh(keyword.trim(), pageable)
                    .map(JamatRokhMapper::toResponse);
        }
    }

    @Transactional
    public JamatRokhResponse update(Long id, UpdateJamatRokhRequest request) {
        JamatRokh jamatRokh = jamatRokhRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jamat Rokh request not found: " + id));

        // Validate if source and destination are being changed and they're different
        String fromId = request.fromMasjidId() != null ? request.fromMasjidId() : jamatRokh.getFromMasjidId();
        String toId = request.toMasjidId() != null ? request.toMasjidId() : jamatRokh.getToMasjidId();
        
        if (fromId.equals(toId)) {
            throw new BadRequestException("Source and destination mosques must be different");
        }

        // Validate number of people matches people names if both provided
        if (request.numberOfPeople() != null && request.peopleNames() != null) {
            if (request.numberOfPeople() != request.peopleNames().length) {
                throw new BadRequestException(
                        "Number of people (" + request.numberOfPeople() + 
                        ") must match the number of names provided (" + request.peopleNames().length + ")");
            }
        }

        JamatRokhMapper.updateEntity(jamatRokh, request);
        JamatRokh updated = jamatRokhRepository.save(jamatRokh);
        return JamatRokhMapper.toResponse(updated);
    }

    @Transactional
    public JamatRokhResponse updateStatus(Long id, String statusValue, String porchaNumber) {
        JamatRokh jamatRokh = jamatRokhRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jamat Rokh request not found: " + id));

        JamatRokhStatus status = JamatRokhStatus.fromValue(statusValue);
        jamatRokh.setStatus(status);

        // Set porcha number if status is completed and porcha number is provided
        if (status == JamatRokhStatus.COMPLETED && porchaNumber != null && !porchaNumber.isEmpty()) {
            jamatRokh.setPorchaNumber(porchaNumber);
        }

        JamatRokh updated = jamatRokhRepository.save(jamatRokh);
        return JamatRokhMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!jamatRokhRepository.existsById(id)) {
            throw new NotFoundException("Jamat Rokh request not found: " + id);
        }
        jamatRokhRepository.deleteById(id);
    }
}
