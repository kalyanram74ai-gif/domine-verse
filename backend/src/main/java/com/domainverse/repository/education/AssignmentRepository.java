package com.domainverse.repository.education;

import com.domainverse.entity.education.Assignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long>, JpaSpecificationExecutor<Assignment> {

    Page<Assignment> findByIsActiveTrue(Pageable pageable);

    List<Assignment> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Assignment> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Assignment> findFirstByIsActiveTrue();

}
