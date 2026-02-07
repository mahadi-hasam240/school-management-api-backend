package com.business.tabligbd.mosque.repository;

import com.business.tabligbd.mosque.domain.entity.Mosque;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface MosqueRepository extends JpaRepository<Mosque, Long>, JpaSpecificationExecutor<Mosque> {
    // Full aggregate load for getById
    @EntityGraph(attributePaths = {
            "prayerTimes",
            "tabligInfo",
            "contactPersons",
            "facilities"
    })
    Optional<Mosque> findDetailsById(Long id);
}

