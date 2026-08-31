package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.Irrigation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IrrigationRepository extends JpaRepository<Irrigation, Long>, JpaSpecificationExecutor<Irrigation> {
    Page<Irrigation> findByIsActiveTrue(Pageable pageable);
    List<Irrigation> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Irrigation> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Irrigation> findFirstByIsActiveTrue();

}
