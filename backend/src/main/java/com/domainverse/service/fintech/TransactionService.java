package com.domainverse.service.fintech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.fintech.TransactionDto;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.Map;

public interface TransactionService {
    PageResponse<TransactionDto> getAll(Pageable pageable);
    PageResponse<TransactionDto> getByUser(Long userId, Pageable pageable);
    TransactionDto getById(Long id);
    TransactionDto getByReference(String reference);
    TransactionDto createTransfer(TransactionDto request);
    TransactionDto createPayment(TransactionDto request);
    TransactionDto createDeposit(TransactionDto request);
    TransactionDto createWithdrawal(TransactionDto request);
    void cancel(Long id);
    void reverse(Long id);
    Map<String, Object> getStats(Long userId);
    BigDecimal getTotalVolume(Long userId);

    long countActive();
    java.util.List<TransactionDto> listActive();
    TransactionDto activate(Long id);
    TransactionDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<TransactionDto> createBulk(java.util.List<TransactionDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
