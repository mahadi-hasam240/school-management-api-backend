package com.business.tabligbd.madrasha.repository;

import com.business.tabligbd.madrasha.domain.entity.Madrasha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MadrashaRepository extends JpaRepository<Madrasha, Long>, JpaSpecificationExecutor<Madrasha> {
}
