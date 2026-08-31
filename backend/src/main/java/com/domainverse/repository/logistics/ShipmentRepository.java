package com.domainverse.repository.logistics;

import com.domainverse.entity.logistics.Shipment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long>, JpaSpecificationExecutor<Shipment> {

    Page<Shipment> findByIsActiveTrue(Pageable pageable);

    List<Shipment> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Shipment> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Shipment> findFirstByIsActiveTrue();

}
