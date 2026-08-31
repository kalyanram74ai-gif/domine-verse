package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.HospitalBilling;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HospitalBillingRepository extends JpaRepository<HospitalBilling, Long>, JpaSpecificationExecutor<HospitalBilling> {

    Page<HospitalBilling> findByIsActiveTrue(Pageable pageable);

    List<HospitalBilling> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<HospitalBilling> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<HospitalBilling> findFirstByIsActiveTrue();

}
