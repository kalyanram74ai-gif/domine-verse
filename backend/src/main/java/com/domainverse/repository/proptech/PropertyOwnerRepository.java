package com.domainverse.repository.proptech;

import com.domainverse.entity.proptech.PropertyOwner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropertyOwnerRepository extends JpaRepository<PropertyOwner, Long>, JpaSpecificationExecutor<PropertyOwner> {
    Page<PropertyOwner> findByIsActiveTrue(Pageable pageable);
    List<PropertyOwner> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<PropertyOwner> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<PropertyOwner> findFirstByIsActiveTrue();

}
