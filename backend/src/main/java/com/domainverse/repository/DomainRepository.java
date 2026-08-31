package com.domainverse.repository;

import com.domainverse.entity.Domain;
import com.domainverse.entity.Domain.DomainStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DomainRepository extends JpaRepository<Domain, Long>, JpaSpecificationExecutor<Domain> {

    Optional<Domain> findByCode(String code);

    boolean existsByCode(String code);

    List<Domain> findByStatusOrderByDisplayOrderAsc(DomainStatus status);

    List<Domain> findByIsActiveTrueOrderByDisplayOrderAsc();

    java.util.List<Domain> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Domain> findFirstByIsActiveTrue();

}
