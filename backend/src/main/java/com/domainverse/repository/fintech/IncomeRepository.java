package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.Income;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long>, JpaSpecificationExecutor<Income> {
    Page<Income> findByUserId(Long userId, Pageable pageable);
    List<Income> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<Income> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Income> findFirstByIsActiveTrue();

}
