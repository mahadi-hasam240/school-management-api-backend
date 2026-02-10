package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.GeoLocation;
import com.business.tabligbd.common.enums.GeoLocationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GeoLocationRepository extends JpaRepository<GeoLocation, Long> {

    Optional<GeoLocation> findByCode(String code);

    List<GeoLocation> findAllByTypeOrderByNameEnAsc(GeoLocationType type);

    List<GeoLocation> findAllByParent_CodeAndTypeOrderByNameEnAsc(String parentCode, GeoLocationType type);
}

