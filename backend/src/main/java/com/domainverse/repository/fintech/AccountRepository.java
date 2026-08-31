package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {
    Page<Account> findByUserId(Long userId, Pageable pageable);
    List<Account> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<Account> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Account> findFirstByIsActiveTrue();

}
