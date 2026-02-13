package com.business.tabligbd.mosque.repository;

import com.business.tabligbd.mosque.domain.entity.Mosque;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface MosqueRepository extends JpaRepository<Mosque, Long>, JpaSpecificationExecutor<Mosque> {
    @EntityGraph(attributePaths = {"prayerTimes", "tabligInfo", "contactPersons"})
    Optional<Mosque> findWithContactsById(Long id);

    // Fetch the second collection (Hibernate merges this into the existing Mosque proxy)
    @EntityGraph(attributePaths = {"facilities"})
    Optional<Mosque> findWithFacilitiesById(Long id);
}

