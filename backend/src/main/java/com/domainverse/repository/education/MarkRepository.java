package com.domainverse.repository.education;

import com.domainverse.entity.education.Mark;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long>, JpaSpecificationExecutor<Mark> {

    Page<Mark> findByIsActiveTrue(Pageable pageable);

    List<Mark> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Mark> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Mark> findFirstByIsActiveTrue();

}
