package com.domainverse.repository.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SecurityLogRepository extends JpaRepository<SecurityLog, Long>, JpaSpecificationExecutor<SecurityLog> {

    Page<SecurityLog> findByIsActiveTrue(Pageable pageable);

    List<SecurityLog> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<SecurityLog> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<SecurityLog> findFirstByIsActiveTrue();

}
