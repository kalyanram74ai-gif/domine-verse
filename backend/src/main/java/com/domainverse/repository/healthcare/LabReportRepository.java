package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.LabReport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LabReportRepository extends JpaRepository<LabReport, Long>, JpaSpecificationExecutor<LabReport> {

    Page<LabReport> findByIsActiveTrue(Pageable pageable);

    List<LabReport> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<LabReport> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<LabReport> findFirstByIsActiveTrue();

}
