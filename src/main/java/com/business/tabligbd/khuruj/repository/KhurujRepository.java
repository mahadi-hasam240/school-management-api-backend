package com.business.tabligbd.khuruj.repository;

import com.business.tabligbd.khuruj.domain.entity.Khuruj;
import com.business.tabligbd.khuruj.domain.enums.KhurujType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface KhurujRepository extends JpaRepository<Khuruj, Long> {

    // All, ordered by created_at desc
    Page<Khuruj> findByOrderByCreatedAtDesc(Pageable pageable);

    // By type
    Page<Khuruj> findByTypeOrderByDateDesc(KhurujType type, Pageable pageable);

    // By district
    Page<Khuruj> findByDistrictOrderByDateDesc(String district, Pageable pageable);

    // By halka
    Page<Khuruj> findByHalkaOrderByDateDesc(String halka, Pageable pageable);

    // By mosque
    Page<Khuruj> findByMosjidIdOrderByDateDesc(String mosjidId, Pageable pageable);

    // By created_by user
    Page<Khuruj> findByCreatedByOrderByCreatedAtDesc(String createdBy, Pageable pageable);

    // By type and district
    Page<Khuruj> findByTypeAndDistrictOrderByDateDesc(KhurujType type, String district, Pageable pageable);

    // By type and halka
    Page<Khuruj> findByTypeAndHalkaOrderByDateDesc(KhurujType type, String halka, Pageable pageable);

    // Date range
    Page<Khuruj> findByDateBetweenOrderByDateDesc(LocalDateTime from, LocalDateTime to, Pageable pageable);

    // Date range with type filter
    Page<Khuruj> findByTypeAndDateBetweenOrderByDateDesc(
            KhurujType type, LocalDateTime from, LocalDateTime to, Pageable pageable);

    // Search by district or created_by
    @Query("SELECT k FROM Khuruj k WHERE " +
           "LOWER(k.district) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(k.createdBy) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "ORDER BY k.createdAt DESC")
    Page<Khuruj> searchKhuruj(@Param("keyword") String keyword, Pageable pageable);

    // Search with type filter
    @Query("SELECT k FROM Khuruj k WHERE " +
           "k.type = :type AND (" +
           "LOWER(k.district) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(k.createdBy) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "ORDER BY k.createdAt DESC")
    Page<Khuruj> searchKhurujByType(
            @Param("keyword") String keyword,
            @Param("type") KhurujType type,
            Pageable pageable);
}
