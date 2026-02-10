package com.business.tabligbd.shamana.repository;

import com.business.tabligbd.shamana.domain.entity.Shamana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ShamanaRepository extends JpaRepository<Shamana, Long>, JpaSpecificationExecutor<Shamana> {
}
