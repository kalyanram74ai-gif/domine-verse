package com.domainverse.repository.networking;

import com.domainverse.entity.networking.NetworkLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NetworkLogRepository extends JpaRepository<NetworkLog, Long>, JpaSpecificationExecutor<NetworkLog> {

    Page<NetworkLog> findByIsActiveTrue(Pageable pageable);

    List<NetworkLog> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<NetworkLog> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<NetworkLog> findFirstByIsActiveTrue();

}
