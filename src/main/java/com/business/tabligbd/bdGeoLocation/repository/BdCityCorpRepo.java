package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.BdCityCorporation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BdCityCorpRepo extends JpaRepository<BdCityCorporation, Long> {
    List<BdCityCorporation> findByDistrict_IdOrderByNameEnAsc(Long districtId);
}
