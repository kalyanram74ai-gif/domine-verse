package com.domainverse.repository.insurance;

import com.domainverse.entity.insurance.Premium;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PremiumRepository extends JpaRepository<Premium, Long>, JpaSpecificationExecutor<Premium> {
    Page<Premium> findByIsActiveTrue(Pageable pageable);
    List<Premium> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Premium> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Premium> findFirstByIsActiveTrue();

}
