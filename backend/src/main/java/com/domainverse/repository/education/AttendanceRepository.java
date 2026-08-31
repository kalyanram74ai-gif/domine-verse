package com.domainverse.repository.education;

import com.domainverse.entity.education.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long>, JpaSpecificationExecutor<Attendance> {

    Page<Attendance> findByIsActiveTrue(Pageable pageable);

    List<Attendance> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Attendance> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Attendance> findFirstByIsActiveTrue();

}
