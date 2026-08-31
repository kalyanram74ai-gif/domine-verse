package com.domainverse.repository.logistics;

import com.domainverse.entity.logistics.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long>, JpaSpecificationExecutor<Vehicle> {

    Page<Vehicle> findByIsActiveTrue(Pageable pageable);

    List<Vehicle> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Vehicle> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Vehicle> findFirstByIsActiveTrue();

}
