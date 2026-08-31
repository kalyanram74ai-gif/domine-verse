package com.domainverse.repository.insurance;

import com.domainverse.entity.insurance.Claim;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long>, JpaSpecificationExecutor<Claim> {
    Page<Claim> findByIsActiveTrue(Pageable pageable);
    List<Claim> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Claim> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Claim> findFirstByIsActiveTrue();

}
