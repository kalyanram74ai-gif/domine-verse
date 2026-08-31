package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.Harvest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HarvestRepository extends JpaRepository<Harvest, Long>, JpaSpecificationExecutor<Harvest> {
    Page<Harvest> findByIsActiveTrue(Pageable pageable);
    List<Harvest> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Harvest> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Harvest> findFirstByIsActiveTrue();

}
