package com.domainverse.repository.legal;

import com.domainverse.entity.legal.Lawyer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LawyerRepository extends JpaRepository<Lawyer, Long>, JpaSpecificationExecutor<Lawyer> {
    Page<Lawyer> findByIsActiveTrue(Pageable pageable);
    List<Lawyer> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Lawyer> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Lawyer> findFirstByIsActiveTrue();

}
