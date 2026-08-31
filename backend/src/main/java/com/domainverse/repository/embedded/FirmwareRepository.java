package com.domainverse.repository.embedded;

import com.domainverse.entity.embedded.Firmware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FirmwareRepository extends JpaRepository<Firmware, Long>, JpaSpecificationExecutor<Firmware> {
    Page<Firmware> findByIsActiveTrue(Pageable pageable);
    List<Firmware> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Firmware> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Firmware> findFirstByIsActiveTrue();

}
