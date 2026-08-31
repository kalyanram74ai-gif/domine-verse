package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.MedicalRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long>, JpaSpecificationExecutor<MedicalRecord> {

    Page<MedicalRecord> findByIsActiveTrue(Pageable pageable);

    List<MedicalRecord> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<MedicalRecord> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<MedicalRecord> findFirstByIsActiveTrue();

}
