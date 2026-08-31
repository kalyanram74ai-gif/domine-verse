package com.domainverse.repository.proptech;

import com.domainverse.entity.proptech.MaintenanceRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long>, JpaSpecificationExecutor<MaintenanceRequest> {
    Page<MaintenanceRequest> findByIsActiveTrue(Pageable pageable);
    List<MaintenanceRequest> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<MaintenanceRequest> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<MaintenanceRequest> findFirstByIsActiveTrue();

}
