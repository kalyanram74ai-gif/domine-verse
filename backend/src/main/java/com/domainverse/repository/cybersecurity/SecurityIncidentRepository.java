package com.domainverse.repository.cybersecurity;

import com.domainverse.entity.cybersecurity.SecurityIncident;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SecurityIncidentRepository extends JpaRepository<SecurityIncident, Long>, JpaSpecificationExecutor<SecurityIncident> {

    Page<SecurityIncident> findByIsActiveTrue(Pageable pageable);

    List<SecurityIncident> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<SecurityIncident> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<SecurityIncident> findFirstByIsActiveTrue();

}
