package com.business.tabligbd.shop.repository;

import com.business.tabligbd.shop.domain.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(String userId, Pageable pageable);

    Page<Order> findByUserIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(String userId, String status, Pageable pageable);
}
