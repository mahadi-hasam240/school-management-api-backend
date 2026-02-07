package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.BdUnion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BdUnionRepo extends JpaRepository<BdUnion, Long> {
    List<BdUnion> findByUpazila_IdOrderByNameEnAsc(Long upazilaId);
}

