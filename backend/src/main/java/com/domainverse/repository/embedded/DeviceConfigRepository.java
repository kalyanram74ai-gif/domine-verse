package com.domainverse.repository.embedded;

import com.domainverse.entity.embedded.DeviceConfig;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeviceConfigRepository extends JpaRepository<DeviceConfig, Long>, JpaSpecificationExecutor<DeviceConfig> {
    Page<DeviceConfig> findByIsActiveTrue(Pageable pageable);
    List<DeviceConfig> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<DeviceConfig> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<DeviceConfig> findFirstByIsActiveTrue();

}
