package com.business.tabligbd.shamana.service;

import com.business.tabligbd.common.exceptions.BadRequestException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.shamana.domain.dto.request.RejectRequest;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaRentRequest;
import com.business.tabligbd.shamana.domain.dto.response.ShamanaRentResponse;
import com.business.tabligbd.shamana.domain.entity.Shamana;
import com.business.tabligbd.shamana.domain.entity.ShamanaRequest;
import com.business.tabligbd.shamana.domain.enums.ShamanaRequestStatus;
import com.business.tabligbd.shamana.mapper.ShamanaRequestMapper;
import com.business.tabligbd.shamana.repository.ShamanaRepository;
import com.business.tabligbd.shamana.repository.ShamanaRequestRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ShamanaRequestService {

    private final ShamanaRequestRepository requestRepository;
    private final ShamanaRepository shamanaRepository;

    public ShamanaRequestService(ShamanaRequestRepository requestRepository,
                                 ShamanaRepository shamanaRepository) {
        this.requestRepository = requestRepository;
        this.shamanaRepository = shamanaRepository;
    }

    @Transactional
    public ShamanaRentResponse submitRequest(ShamanaRentRequest request) {
        Shamana shamana = shamanaRepository.findById(request.shamanaId())
                .orElseThrow(() -> new NotFoundException("Shamana not found: " + request.shamanaId()));

        if (!shamana.getIsAvailable()) {
            throw new BadRequestException("This shamana is not available for rent: " + shamana.getName());
        }

        LocalDate startDate = request.startDate();
        if (startDate.isBefore(LocalDate.now())) {
            throw new BadRequestException("Start date cannot be in the past");
        }

        LocalDate endDate = startDate.plusDays(shamana.getRentalDays());

        ShamanaRequest entity = new ShamanaRequest();
        entity.setUserId(request.userId());
        entity.setUserName(request.userName());
        entity.setUserPhone(request.userPhone());
        entity.setAddress(request.address());
        entity.setNotes(request.notes());
        entity.setShamana(shamana);
        entity.setShamanaName(shamana.getName());
        entity.setRentalPrice(shamana.getRentalPrice());
        entity.setRentalDays(shamana.getRentalDays());
        entity.setStartDate(startDate);
        entity.setEndDate(endDate);
        entity.setStatus(ShamanaRequestStatus.PENDING.name());

        ShamanaRequest saved = requestRepository.save(entity);
        return ShamanaRequestMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public ShamanaRentResponse getById(Long id) {
        ShamanaRequest r = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana request not found: " + id));
        return ShamanaRequestMapper.toResponse(r);
    }

    @Transactional(readOnly = true)
    public Page<ShamanaRentResponse> getUserRequests(String userId, String status, Pageable pageable) {
        if (StringUtils.hasText(status)) {
            return requestRepository
                    .findByUserIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(userId, status.toUpperCase(), pageable)
                    .map(ShamanaRequestMapper::toResponse);
        }
        return requestRepository
                .findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(userId, pageable)
                .map(ShamanaRequestMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<ShamanaRentResponse> getAllRequests(String status, Pageable pageable) {
        if (StringUtils.hasText(status)) {
            return requestRepository
                    .findByStatusAndIsActiveTrueOrderByCreatedAtDesc(status.toUpperCase(), pageable)
                    .map(ShamanaRequestMapper::toResponse);
        }
        return requestRepository
                .findByIsActiveTrueOrderByCreatedAtDesc(pageable)
                .map(ShamanaRequestMapper::toResponse);
    }

    @Transactional
    public ShamanaRentResponse approveRequest(Long id) {
        ShamanaRequest r = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana request not found: " + id));

        if (!ShamanaRequestStatus.PENDING.name().equals(r.getStatus())) {
            throw new BadRequestException("Only PENDING requests can be approved. Current status: " + r.getStatus());
        }

        r.setStatus(ShamanaRequestStatus.APPROVED.name());
        r.setApprovedAt(LocalDateTime.now());

        ShamanaRequest updated = requestRepository.save(r);
        return ShamanaRequestMapper.toResponse(updated);
    }

    @Transactional
    public ShamanaRentResponse rejectRequest(Long id, RejectRequest request) {
        ShamanaRequest r = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana request not found: " + id));

        if (!ShamanaRequestStatus.PENDING.name().equals(r.getStatus())) {
            throw new BadRequestException("Only PENDING requests can be rejected. Current status: " + r.getStatus());
        }

        r.setStatus(ShamanaRequestStatus.REJECTED.name());
        r.setRejectionReason(request.rejectionReason());

        ShamanaRequest updated = requestRepository.save(r);
        return ShamanaRequestMapper.toResponse(updated);
    }

    @Transactional
    public ShamanaRentResponse completeRequest(Long id) {
        ShamanaRequest r = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana request not found: " + id));

        if (!ShamanaRequestStatus.APPROVED.name().equals(r.getStatus())) {
            throw new BadRequestException("Only APPROVED requests can be marked complete. Current status: " + r.getStatus());
        }

        r.setStatus(ShamanaRequestStatus.COMPLETED.name());

        ShamanaRequest updated = requestRepository.save(r);
        return ShamanaRequestMapper.toResponse(updated);
    }

    @Transactional
    public ShamanaRentResponse cancelRequest(Long id, String userId) {
        ShamanaRequest r = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Shamana request not found: " + id));

        if (!r.getUserId().equals(userId)) {
            throw new BadRequestException("You can only cancel your own requests");
        }

        if (!ShamanaRequestStatus.PENDING.name().equals(r.getStatus())) {
            throw new BadRequestException("Only PENDING requests can be cancelled. Current status: " + r.getStatus());
        }

        r.setStatus(ShamanaRequestStatus.CANCELLED.name());

        ShamanaRequest updated = requestRepository.save(r);
        return ShamanaRequestMapper.toResponse(updated);
    }
}
