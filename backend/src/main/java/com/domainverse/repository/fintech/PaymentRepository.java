package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>, JpaSpecificationExecutor<Payment> {
    Page<Payment> findByUserId(Long userId, Pageable pageable);
    List<Payment> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<Payment> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Payment> findFirstByIsActiveTrue();

}
