package com.domainverse.repository.agriculture;

import com.domainverse.entity.agriculture.Crop;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CropRepository extends JpaRepository<Crop, Long>, JpaSpecificationExecutor<Crop> {
    Page<Crop> findByIsActiveTrue(Pageable pageable);
    List<Crop> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Crop> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Crop> findFirstByIsActiveTrue();

}
