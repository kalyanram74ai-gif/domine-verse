package com.domainverse.repository.education;

import com.domainverse.entity.education.Subject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long>, JpaSpecificationExecutor<Subject> {

    Page<Subject> findByIsActiveTrue(Pageable pageable);

    List<Subject> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Subject> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Subject> findFirstByIsActiveTrue();

}
