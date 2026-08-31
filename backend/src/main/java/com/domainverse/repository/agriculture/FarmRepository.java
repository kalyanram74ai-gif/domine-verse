package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.Farm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FarmRepository extends JpaRepository<Farm, Long>, JpaSpecificationExecutor<Farm> {
    Page<Farm> findByIsActiveTrue(Pageable pageable);
    List<Farm> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Farm> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Farm> findFirstByIsActiveTrue();

}
