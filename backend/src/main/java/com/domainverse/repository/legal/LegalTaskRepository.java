package com.domainverse.repository.legal;

import com.domainverse.entity.legal.LegalTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LegalTaskRepository extends JpaRepository<LegalTask, Long>, JpaSpecificationExecutor<LegalTask> {
    Page<LegalTask> findByIsActiveTrue(Pageable pageable);
    List<LegalTask> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<LegalTask> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<LegalTask> findFirstByIsActiveTrue();

}
