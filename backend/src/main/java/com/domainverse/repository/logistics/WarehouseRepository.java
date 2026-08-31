package com.domainverse.repository.logistics;

import com.domainverse.entity.logistics.Warehouse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long>, JpaSpecificationExecutor<Warehouse> {

    Page<Warehouse> findByIsActiveTrue(Pageable pageable);

    List<Warehouse> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Warehouse> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Warehouse> findFirstByIsActiveTrue();

}
