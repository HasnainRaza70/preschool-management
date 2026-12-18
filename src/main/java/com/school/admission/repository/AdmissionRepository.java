package com.school.admission.repository;

import com.school.admission.entity.AdmissionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmissionRepository extends JpaRepository<AdmissionApplication, Long> {

    List<AdmissionApplication> findByStatusOrderByCreatedAtDesc(String status);

    List<AdmissionApplication> findAllByOrderByCreatedAtDesc();

    long countByStatus(String status);

    @Query("SELECT a FROM AdmissionApplication a WHERE " +
           "LOWER(a.studentName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(a.parentName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "a.mobileNumber LIKE CONCAT('%', :query, '%') OR " +
           "LOWER(a.email) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "ORDER BY a.createdAt DESC")
    List<AdmissionApplication> searchApplications(@Param("query") String query);
}
