package com.business.tabligbd.mosque.repository;

import com.business.tabligbd.mosque.domain.entity.MosqueContactPerson;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MosqueContactPersonRepository extends JpaRepository<MosqueContactPerson, Long> {

    Page<MosqueContactPerson> findByMosque_Id(Long mosqueId, Pageable pageable);

    boolean existsByIdAndMosque_Id(Long id, Long mosqueId);
}

