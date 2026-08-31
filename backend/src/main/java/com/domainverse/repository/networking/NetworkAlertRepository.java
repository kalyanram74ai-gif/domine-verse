package com.domainverse.repository.networking;

import com.domainverse.entity.networking.NetworkAlert;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NetworkAlertRepository extends JpaRepository<NetworkAlert, Long>, JpaSpecificationExecutor<NetworkAlert> {

    Page<NetworkAlert> findByIsActiveTrue(Pageable pageable);

    List<NetworkAlert> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<NetworkAlert> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<NetworkAlert> findFirstByIsActiveTrue();

}
