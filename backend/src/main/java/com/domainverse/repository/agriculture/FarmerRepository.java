package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.Farmer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long>, JpaSpecificationExecutor<Farmer> {
    Page<Farmer> findByIsActiveTrue(Pageable pageable);
    List<Farmer> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Farmer> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Farmer> findFirstByIsActiveTrue();

}
