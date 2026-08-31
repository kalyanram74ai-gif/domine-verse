package com.domainverse.repository.legal;

import com.domainverse.entity.legal.LegalCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LegalCaseRepository extends JpaRepository<LegalCase, Long>, JpaSpecificationExecutor<LegalCase> {
    Page<LegalCase> findByIsActiveTrue(Pageable pageable);
    List<LegalCase> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<LegalCase> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<LegalCase> findFirstByIsActiveTrue();

}
