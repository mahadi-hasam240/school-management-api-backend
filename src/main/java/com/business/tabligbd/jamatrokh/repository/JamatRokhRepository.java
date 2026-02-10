package com.business.tabligbd.jamatrokh.repository;

import com.business.tabligbd.jamatrokh.domain.entity.JamatRokh;
import com.business.tabligbd.jamatrokh.domain.enums.JamatRokhStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JamatRokhRepository extends JpaRepository<JamatRokh, Long> {

    // Get all jamat rokh requests ordered by creation date
    Page<JamatRokh> findByOrderByCreatedAtDesc(Pageable pageable);

    // Get requests by user
    Page<JamatRokh> findByRequestedByOrderByCreatedAtDesc(String requestedBy, Pageable pageable);

    // Get requests by status
    Page<JamatRokh> findByStatusOrderByCreatedAtDesc(JamatRokhStatus status, Pageable pageable);

    // Get requests by status and user
    Page<JamatRokh> findByStatusAndRequestedByOrderByCreatedAtDesc(
            JamatRokhStatus status, String requestedBy, Pageable pageable);

    // Get requests departing from a specific mosque
    Page<JamatRokh> findByFromMasjidIdOrderByCreatedAtDesc(String fromMasjidId, Pageable pageable);

    // Get requests going to a specific mosque
    Page<JamatRokh> findByToMasjidIdOrderByCreatedAtDesc(String toMasjidId, Pageable pageable);

    // Search by mosque names or people names
    @Query("SELECT j FROM JamatRokh j WHERE " +
           "LOWER(j.fromMasjidName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.toMasjidName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.requestedByName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "CAST(j.peopleNames AS string) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "ORDER BY j.createdAt DESC")
    Page<JamatRokh> searchJamatRokh(@Param("keyword") String keyword, Pageable pageable);

    // Search with status filter
    @Query("SELECT j FROM JamatRokh j WHERE " +
           "j.status = :status AND (" +
           "LOWER(j.fromMasjidName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.toMasjidName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.requestedByName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "CAST(j.peopleNames AS string) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "ORDER BY j.createdAt DESC")
    Page<JamatRokh> searchJamatRokhByStatus(
            @Param("keyword") String keyword,
            @Param("status") JamatRokhStatus status,
            Pageable pageable);

    // Get requests by district (from or to)
    @Query("SELECT j FROM JamatRokh j WHERE " +
           "j.fromDistrict = :district OR j.toDistrict = :district " +
           "ORDER BY j.createdAt DESC")
    Page<JamatRokh> findByDistrict(@Param("district") String district, Pageable pageable);
}
