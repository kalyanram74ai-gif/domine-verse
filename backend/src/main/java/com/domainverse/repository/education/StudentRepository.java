package com.domainverse.repository.education;

import com.domainverse.entity.education.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>, JpaSpecificationExecutor<Student> {

    Page<Student> findByIsActiveTrue(Pageable pageable);

    List<Student> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Student> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Student> findFirstByIsActiveTrue();

}
