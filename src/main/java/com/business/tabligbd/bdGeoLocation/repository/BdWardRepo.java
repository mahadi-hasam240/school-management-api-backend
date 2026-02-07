package com.business.tabligbd.bdGeoLocation.repository;

import com.business.tabligbd.bdGeoLocation.domain.entity.BdWard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BdWardRepo extends JpaRepository<BdWard, Long> {
    List<BdWard> findByUnion_IdOrderByWardNoAsc(Long unionId);
    List<BdWard> findByCityCorporation_IdOrderByWardNoAsc(Long cityCorpId);
}