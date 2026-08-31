package com.domainverse.repository.healthcare;

import com.domainverse.entity.healthcare.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long>, JpaSpecificationExecutor<Doctor> {

    Page<Doctor> findByIsActiveTrue(Pageable pageable);

    List<Doctor> findByIsActiveTrue();

    long countByIsActiveTrue();

    java.util.List<Doctor> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Doctor> findFirstByIsActiveTrue();

}
