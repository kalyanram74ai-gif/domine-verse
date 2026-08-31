package com.domainverse.repository.embedded;

import com.domainverse.entity.embedded.SensorData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SensorDataRepository extends JpaRepository<SensorData, Long>, JpaSpecificationExecutor<SensorData> {
    Page<SensorData> findByIsActiveTrue(Pageable pageable);
    List<SensorData> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<SensorData> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<SensorData> findFirstByIsActiveTrue();

}
