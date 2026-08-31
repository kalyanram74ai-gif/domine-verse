package com.domainverse.repository.logistics;

import com.domainverse.entity.logistics.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long>, JpaSpecificationExecutor<Driver> {

    Page<Driver> findByIsActiveTrue(Pageable pageable);

    List<Driver> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Driver> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Driver> findFirstByIsActiveTrue();

}
