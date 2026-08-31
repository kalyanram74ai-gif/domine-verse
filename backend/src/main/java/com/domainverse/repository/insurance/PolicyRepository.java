package com.domainverse.repository.insurance;

import com.domainverse.entity.insurance.Policy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long>, JpaSpecificationExecutor<Policy> {
    Page<Policy> findByIsActiveTrue(Pageable pageable);
    List<Policy> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Policy> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Policy> findFirstByIsActiveTrue();

}
