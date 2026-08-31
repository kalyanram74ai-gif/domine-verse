package com.domainverse.repository.networking;

import com.domainverse.entity.networking.NetworkDevice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NetworkDeviceRepository extends JpaRepository<NetworkDevice, Long>, JpaSpecificationExecutor<NetworkDevice> {

    Page<NetworkDevice> findByIsActiveTrue(Pageable pageable);

    List<NetworkDevice> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<NetworkDevice> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<NetworkDevice> findFirstByIsActiveTrue();

}
