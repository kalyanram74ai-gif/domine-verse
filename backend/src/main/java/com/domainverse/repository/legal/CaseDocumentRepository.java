package com.domainverse.repository.legal;

import com.domainverse.entity.legal.CaseDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CaseDocumentRepository extends JpaRepository<CaseDocument, Long>, JpaSpecificationExecutor<CaseDocument> {
    Page<CaseDocument> findByIsActiveTrue(Pageable pageable);
    List<CaseDocument> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<CaseDocument> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<CaseDocument> findFirstByIsActiveTrue();

}
