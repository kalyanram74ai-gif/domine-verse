package com.domainverse.repository.cybersecurity;

import com.domainverse.entity.cybersecurity.Threat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ThreatRepository extends JpaRepository<Threat, Long>, JpaSpecificationExecutor<Threat> {

    Page<Threat> findByIsActiveTrue(Pageable pageable);

    List<Threat> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Threat> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Threat> findFirstByIsActiveTrue();

}
