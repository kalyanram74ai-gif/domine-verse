package com.domainverse.repository.fintech;

import com.domainverse.entity.fintech.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long>, JpaSpecificationExecutor<Wallet> {
    Page<Wallet> findByUserId(Long userId, Pageable pageable);
    List<Wallet> findByUserId(Long userId);
    long countByUserId(Long userId);

    java.util.List<Wallet> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Wallet> findFirstByIsActiveTrue();

}
