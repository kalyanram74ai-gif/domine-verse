package com.domainverse.repository.embedded;

import com.domainverse.entity.embedded.DeviceAlert;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeviceAlertRepository extends JpaRepository<DeviceAlert, Long>, JpaSpecificationExecutor<DeviceAlert> {
    Page<DeviceAlert> findByIsActiveTrue(Pageable pageable);
    List<DeviceAlert> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<DeviceAlert> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<DeviceAlert> findFirstByIsActiveTrue();

}
