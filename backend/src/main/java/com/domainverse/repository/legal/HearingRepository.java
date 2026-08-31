package com.domainverse.repository.legal;

import com.domainverse.entity.legal.Hearing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HearingRepository extends JpaRepository<Hearing, Long>, JpaSpecificationExecutor<Hearing> {
    Page<Hearing> findByIsActiveTrue(Pageable pageable);
    List<Hearing> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Hearing> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Hearing> findFirstByIsActiveTrue();

}
