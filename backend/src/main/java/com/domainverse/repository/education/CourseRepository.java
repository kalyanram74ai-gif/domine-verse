package com.domainverse.repository.education;

import com.domainverse.entity.education.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long>, JpaSpecificationExecutor<Course> {

    Page<Course> findByIsActiveTrue(Pageable pageable);

    List<Course> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Course> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Course> findFirstByIsActiveTrue();

}
