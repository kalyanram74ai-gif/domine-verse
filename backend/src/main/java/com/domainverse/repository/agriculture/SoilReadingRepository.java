package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.SoilReading;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SoilReadingRepository extends JpaRepository<SoilReading, Long>, JpaSpecificationExecutor<SoilReading> {
    Page<SoilReading> findByIsActiveTrue(Pageable pageable);
    List<SoilReading> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<SoilReading> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<SoilReading> findFirstByIsActiveTrue();

}
