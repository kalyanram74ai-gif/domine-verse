package com.domainverse.repository.proptech;

import com.domainverse.entity.proptech.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {
    Page<Property> findByIsActiveTrue(Pageable pageable);
    List<Property> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Property> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Property> findFirstByIsActiveTrue();

}
