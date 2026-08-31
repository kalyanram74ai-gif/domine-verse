package com.domainverse.repository.insurance;

import com.domainverse.entity.insurance.InsuranceCustomer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InsuranceCustomerRepository extends JpaRepository<InsuranceCustomer, Long>, JpaSpecificationExecutor<InsuranceCustomer> {
    Page<InsuranceCustomer> findByIsActiveTrue(Pageable pageable);
    List<InsuranceCustomer> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<InsuranceCustomer> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<InsuranceCustomer> findFirstByIsActiveTrue();

}
