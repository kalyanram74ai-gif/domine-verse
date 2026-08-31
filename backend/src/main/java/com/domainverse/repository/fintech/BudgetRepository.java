package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.Budget;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long>, JpaSpecificationExecutor<Budget> {
    Page<Budget> findByUserId(Long userId, Pageable pageable);
    List<Budget> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<Budget> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Budget> findFirstByIsActiveTrue();

}
