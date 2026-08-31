package com.domainverse.repository.education;

import com.domainverse.entity.education.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long>, JpaSpecificationExecutor<Exam> {

    Page<Exam> findByIsActiveTrue(Pageable pageable);

    List<Exam> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Exam> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Exam> findFirstByIsActiveTrue();

}
