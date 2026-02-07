package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.BdUpazila;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BdUpazilaRepo extends JpaRepository<BdUpazila, Long> {
    List<BdUpazila> findByDistrict_IdOrderByNameEnAsc(Long districtId);
}
