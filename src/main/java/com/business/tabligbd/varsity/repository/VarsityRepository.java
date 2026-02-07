package com.business.tabligbd.varsity.repository;

import com.business.tabligbd.varsity.domain.entity.Varsity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VarsityRepository extends JpaRepository<Varsity, Long>, JpaSpecificationExecutor<Varsity> {
}
