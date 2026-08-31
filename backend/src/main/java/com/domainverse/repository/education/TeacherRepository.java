package com.domainverse.repository.education;

import com.domainverse.entity.education.Teacher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long>, JpaSpecificationExecutor<Teacher> {

    Page<Teacher> findByIsActiveTrue(Pageable pageable);

    List<Teacher> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Teacher> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Teacher> findFirstByIsActiveTrue();

}
