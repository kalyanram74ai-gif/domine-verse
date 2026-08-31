package com.domainverse.service.impl.fintech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.fintech.TransactionDto;
import com.domainverse.entity.fintech.Transaction;
import com.domainverse.exception.BadRequestException;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.fintech.TransactionRepository;
import com.domainverse.service.fintech.TransactionService;
import com.domainverse.util.ReferenceNumberGenerator;
import com.domainverse.util.ValidationUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<TransactionDto> getAll(Pageable pageable) {
        return PageResponse.from(transactionRepository.findAll(pageable).map(TransactionDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<TransactionDto> getByUser(Long userId, Pageable pageable) {
        return PageResponse.from(transactionRepository.findByUserId(userId, pageable).map(TransactionDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getById(Long id) {
        return TransactionDto.fromEntity(find(id));
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getByReference(String reference) {
        return transactionRepository.findAll().stream()
                .filter(t -> reference.equals(t.getReferenceNumber()))
                .findFirst()
                .map(TransactionDto::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "reference", reference));
    }

    @Override
    @Transactional
    public TransactionDto createTransfer(TransactionDto request) {
        ValidationUtils.requireNonNull(request.getUserId(), "userId");
        ValidationUtils.requirePositive(request.getAmount(), "amount");
        Transaction txn = buildBase(request, Transaction.TransactionType.TRANSFER, Transaction.Direction.DEBIT);
        txn.setStatus(Transaction.TransactionStatus.COMPLETED);
        txn.setProcessedAt(LocalDateTime.now());
        txn.setNetAmount(request.getAmount().subtract(txn.getFee() != null ? txn.getFee() : BigDecimal.ZERO));
        return TransactionDto.fromEntity(transactionRepository.save(txn));
    }

    @Override
    @Transactional
    public TransactionDto createPayment(TransactionDto request) {
        ValidationUtils.requireNonNull(request.getUserId(), "userId");
        ValidationUtils.requirePositive(request.getAmount(), "amount");
        Transaction txn = buildBase(request, Transaction.TransactionType.PAYMENT, Transaction.Direction.DEBIT);
        txn.setStatus(Transaction.TransactionStatus.PROCESSING);
        return TransactionDto.fromEntity(transactionRepository.save(txn));
    }

    @Override
    @Transactional
    public TransactionDto createDeposit(TransactionDto request) {
        ValidationUtils.requireNonNull(request.getUserId(), "userId");
        ValidationUtils.requirePositive(request.getAmount(), "amount");
        Transaction txn = buildBase(request, Transaction.TransactionType.DEPOSIT, Transaction.Direction.CREDIT);
        txn.setStatus(Transaction.TransactionStatus.COMPLETED);
        txn.setProcessedAt(LocalDateTime.now());
        txn.setNetAmount(request.getAmount());
        return TransactionDto.fromEntity(transactionRepository.save(txn));
    }

    @Override
    @Transactional
    public TransactionDto createWithdrawal(TransactionDto request) {
        ValidationUtils.requireNonNull(request.getUserId(), "userId");
        ValidationUtils.requirePositive(request.getAmount(), "amount");
        Transaction txn = buildBase(request, Transaction.TransactionType.WITHDRAWAL, Transaction.Direction.DEBIT);
        txn.setStatus(Transaction.TransactionStatus.PENDING);
        return TransactionDto.fromEntity(transactionRepository.save(txn));
    }

    @Override
    @Transactional
    public void cancel(Long id) {
        Transaction txn = find(id);
        if (txn.getStatus() == Transaction.TransactionStatus.COMPLETED) {
            throw new BadRequestException("Cannot cancel completed transaction");
        }
        txn.setStatus(Transaction.TransactionStatus.CANCELLED);
        transactionRepository.save(txn);
    }

    @Override
    @Transactional
    public void reverse(Long id) {
        Transaction original = find(id);
        if (original.getStatus() != Transaction.TransactionStatus.COMPLETED) {
            throw new BadRequestException("Only completed transactions can be reversed");
        }
        Transaction reversal = Transaction.builder()
                .referenceNumber(ReferenceNumberGenerator.transactionRef())
                .userId(original.getUserId())
                .accountId(original.getAccountId())
                .walletId(original.getWalletId())
                .transactionType(original.getTransactionType())
                .direction(original.getDirection() == Transaction.Direction.CREDIT
                        ? Transaction.Direction.DEBIT : Transaction.Direction.CREDIT)
                .amount(original.getAmount())
                .fee(BigDecimal.ZERO)
                .netAmount(original.getAmount())
                .currency(original.getCurrency())
                .status(Transaction.TransactionStatus.COMPLETED)
                .description("Reversal of " + original.getReferenceNumber())
                .processedAt(LocalDateTime.now())
                .build();
        reversal.setIsActive(true);
        transactionRepository.save(reversal);
        original.setStatus(Transaction.TransactionStatus.REVERSED);
        transactionRepository.save(original);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        long total = transactionRepository.countByUserId(userId);
        stats.put("totalTransactions", total);
        stats.put("totalVolume", getTotalVolume(userId));
        return stats;
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalVolume(Long userId) {
        return transactionRepository.findByUserId(userId).stream()
                .filter(t -> t.getStatus() == Transaction.TransactionStatus.COMPLETED)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Transaction find(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction", "id", id));
    }

    private Transaction buildBase(TransactionDto req, Transaction.TransactionType type, Transaction.Direction dir) {
        Transaction txn = Transaction.builder()
                .referenceNumber(ReferenceNumberGenerator.transactionRef())
                .userId(req.getUserId())
                .accountId(req.getAccountId())
                .walletId(req.getWalletId())
                .counterpartyName(req.getCounterpartyName())
                .counterpartyAccountNumber(req.getCounterpartyAccountNumber())
                .transactionType(type)
                .direction(dir)
                .amount(req.getAmount())
                .fee(req.getFee() != null ? req.getFee() : BigDecimal.ZERO)
                .currency(req.getCurrency() != null ? req.getCurrency() : "USD")
                .description(req.getDescription())
                .category(req.getCategory())
                .merchantName(req.getMerchantName())
                .channel(req.getChannel() != null ? req.getChannel() : "API")
                .isFlagged(false)
                .build();
        txn.setIsActive(true);
        return txn;
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<TransactionDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(TransactionDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public TransactionDto activate(Long id) {
        Transaction entity = find(id);
        entity.setIsActive(true);
        return TransactionDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public TransactionDto deactivate(Long id) {
        Transaction entity = find(id);
        entity.setIsActive(false);
        return TransactionDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<TransactionDto> createBulk(java.util.List<TransactionDto> requests) {
        java.util.List<TransactionDto> results = new java.util.ArrayList<>();
        for (TransactionDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<TransactionDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(TransactionDto::fromEntity);
    }

    @Transactional
    public void softDeleteAll(java.util.List<Long> ids) {
        for (Long id : ids) {
            repository.findById(id).ifPresent(e -> {
                e.setIsActive(false);
                repository.save(e);
            });
        }
    }

}
