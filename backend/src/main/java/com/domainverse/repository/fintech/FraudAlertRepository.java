package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.FraudAlert;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long>, JpaSpecificationExecutor<FraudAlert> {
    Page<FraudAlert> findByUserId(Long userId, Pageable pageable);
    List<FraudAlert> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<FraudAlert> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<FraudAlert> findFirstByIsActiveTrue();

}
