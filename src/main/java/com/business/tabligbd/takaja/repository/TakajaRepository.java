package com.business.tabligbd.takaja.repository;

import com.business.tabligbd.takaja.domain.entity.Takaja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TakajaRepository extends JpaRepository<Takaja, Long>, JpaSpecificationExecutor<Takaja> {
}
