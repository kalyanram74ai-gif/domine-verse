package com.domainverse.repository.proptech;

import com.domainverse.entity.proptech.Tenant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long>, JpaSpecificationExecutor<Tenant> {
    Page<Tenant> findByIsActiveTrue(Pageable pageable);
    List<Tenant> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Tenant> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Tenant> findFirstByIsActiveTrue();

}
