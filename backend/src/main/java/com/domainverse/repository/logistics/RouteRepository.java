package com.domainverse.repository.logistics;

import com.domainverse.entity.logistics.Route;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long>, JpaSpecificationExecutor<Route> {

    Page<Route> findByIsActiveTrue(Pageable pageable);

    List<Route> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Route> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Route> findFirstByIsActiveTrue();

}
