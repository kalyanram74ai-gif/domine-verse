package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.Prescription;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long>, JpaSpecificationExecutor<Prescription> {

    Page<Prescription> findByIsActiveTrue(Pageable pageable);

    List<Prescription> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Prescription> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Prescription> findFirstByIsActiveTrue();

}
