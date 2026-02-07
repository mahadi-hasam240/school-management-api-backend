package com.business.tabligbd.mosque.repository;

import com.business.tabligbd.mosque.domain.entity.Mosque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MosqueRepository extends JpaRepository<Mosque, Long>, JpaSpecificationExecutor<Mosque> {
}

