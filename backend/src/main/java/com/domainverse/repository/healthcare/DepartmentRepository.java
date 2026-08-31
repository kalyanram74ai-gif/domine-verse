package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>, JpaSpecificationExecutor<Department> {

    Page<Department> findByIsActiveTrue(Pageable pageable);

    List<Department> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Department> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Department> findFirstByIsActiveTrue();

}
