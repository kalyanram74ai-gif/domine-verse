package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {

    Page<Patient> findByIsActiveTrue(Pageable pageable);

    List<Patient> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Patient> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Patient> findFirstByIsActiveTrue();

}
