package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long>, JpaSpecificationExecutor<Appointment> {

    Page<Appointment> findByIsActiveTrue(Pageable pageable);

    List<Appointment> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Appointment> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Appointment> findFirstByIsActiveTrue();

}
