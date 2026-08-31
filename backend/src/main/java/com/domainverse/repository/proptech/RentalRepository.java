package com.domainverse.repository.proptech;

import com.domainverse.entity.proptech.Rental;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long>, JpaSpecificationExecutor<Rental> {
    Page<Rental> findByIsActiveTrue(Pageable pageable);
    List<Rental> findByIsActiveTrue();
    long countByIsActiveTrue();

    java.util.List<Rental> findTop10ByIsActiveTrueOrderByIdDesc();
    long countByIsActiveFalse();
    java.util.Optional<Rental> findFirstByIsActiveTrue();

}
