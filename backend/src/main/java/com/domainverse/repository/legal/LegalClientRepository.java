package com.domainverse.repository.legal;

import com.domainverse.entity.legal.LegalClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LegalClientRepository extends JpaRepository<LegalClient, Long>, JpaSpecificationExecutor<LegalClient> {
    Page<LegalClient> findByIsActiveTrue(Pageable pageable);
    List<LegalClient> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<LegalClient> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<LegalClient> findFirstByIsActiveTrue();

}
