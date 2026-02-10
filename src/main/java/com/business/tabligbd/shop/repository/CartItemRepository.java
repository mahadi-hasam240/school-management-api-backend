package com.business.tabligbd.shop.repository;

import com.business.tabligbd.shop.domain.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUserIdOrderByCreatedAtDesc(String userId);

    Optional<CartItem> findByUserIdAndProductId(String userId, Long productId);

    void deleteByUserId(String userId);

    long countByUserId(String userId);
}
