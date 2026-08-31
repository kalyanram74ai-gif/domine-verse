package com.domainverse.repository.embedded;

import com.domainverse.entity.embedded.EmbeddedDevice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmbeddedDeviceRepository extends JpaRepository<EmbeddedDevice, Long>, JpaSpecificationExecutor<EmbeddedDevice> {
    Page<EmbeddedDevice> findByIsActiveTrue(Pageable pageable);
    List<EmbeddedDevice> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<EmbeddedDevice> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<EmbeddedDevice> findFirstByIsActiveTrue();

}
