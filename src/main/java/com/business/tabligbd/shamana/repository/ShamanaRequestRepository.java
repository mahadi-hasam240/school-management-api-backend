package com.business.tabligbd.shamana.repository;

import com.business.tabligbd.shamana.domain.entity.ShamanaRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShamanaRequestRepository extends JpaRepository<ShamanaRequest, Long> {

    Page<ShamanaRequest> findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(String userId, Pageable pageable);

    Page<ShamanaRequest> findByUserIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(String userId, String status, Pageable pageable);

    Page<ShamanaRequest> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);

    Page<ShamanaRequest> findByStatusAndIsActiveTrueOrderByCreatedAtDesc(String status, Pageable pageable);
}
