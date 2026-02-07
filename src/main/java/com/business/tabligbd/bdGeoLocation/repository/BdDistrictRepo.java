package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.BdDistrict;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BdDistrictRepo extends JpaRepository<BdDistrict, Long> {
    List<BdDistrict> findByDivision_IdOrderByNameEnAsc(Long divisionId);
}
