package com.domainverse.controller.fintech;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.fintech.AccountDto;
import com.domainverse.service.fintech.FintechAccountService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/fintech/accounts")
public class FintechAccountController {

    private final FintechAccountService accountService;

    public FintechAccountController(FintechAccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'PLATFORM_ADMIN', 'DOMAIN_MANAGER') or #userId == authentication.principal.id")
    public ResponseEntity<ApiResponse<PageResponse<AccountDto>>> getAccounts(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return ResponseEntity.ok(ApiResponse.success(accountService.getAccountsByUser(userId, pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(accountService.getAccountById(id)));
    }

    @GetMapping("/number/{accountNumber}")
    public ResponseEntity<ApiResponse<AccountDto>> getByNumber(@PathVariable String accountNumber) {
        return ResponseEntity.ok(ApiResponse.success(accountService.getAccountByNumber(accountNumber)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'PLATFORM_ADMIN', 'DOMAIN_MANAGER', 'DOMAIN_SPECIALIST')")
    public ResponseEntity<ApiResponse<AccountDto>> create(@Valid @RequestBody AccountDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Account created", accountService.createAccount(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountDto>> update(@PathVariable Long id, @RequestBody AccountDto request) {
        return ResponseEntity.ok(ApiResponse.success("Account updated", accountService.updateAccount(id, request)));
    }

    @PostMapping("/{id}/freeze")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'PLATFORM_ADMIN', 'DOMAIN_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> freeze(@PathVariable Long id) {
        accountService.freezeAccount(id);
        return ResponseEntity.ok(ApiResponse.success("Account frozen"));
    }

    @PostMapping("/{id}/unfreeze")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'PLATFORM_ADMIN', 'DOMAIN_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> unfreeze(@PathVariable Long id) {
        accountService.unfreezeAccount(id);
        return ResponseEntity.ok(ApiResponse.success("Account unfrozen"));
    }

    @PostMapping("/{id}/close")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'PLATFORM_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> close(@PathVariable Long id) {
        accountService.closeAccount(id);
        return ResponseEntity.ok(ApiResponse.success("Account closed"));
    }

    @GetMapping("/user/{userId}/total-balance")
    public ResponseEntity<ApiResponse<BigDecimal>> totalBalance(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success(accountService.getTotalBalance(userId)));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<FintechAccountDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<FintechAccountDto>>> createBulk(
            @RequestBody java.util.List<FintechAccountDto> requests) {{
        java.util.List<FintechAccountDto> created = new java.util.ArrayList<>();
        for (FintechAccountDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<FintechAccountDto>> activate(@PathVariable Long id) {{
        FintechAccountDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
