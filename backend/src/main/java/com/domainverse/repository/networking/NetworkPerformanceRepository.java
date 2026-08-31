package com.domainverse.repository.networking;

import com.domainverse.entity.networking.NetworkPerformance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NetworkPerformanceRepository extends JpaRepository<NetworkPerformance, Long>, JpaSpecificationExecutor<NetworkPerformance> {

    Page<NetworkPerformance> findByIsActiveTrue(Pageable pageable);

    List<NetworkPerformance> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<NetworkPerformance> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<NetworkPerformance> findFirstByIsActiveTrue();

}
