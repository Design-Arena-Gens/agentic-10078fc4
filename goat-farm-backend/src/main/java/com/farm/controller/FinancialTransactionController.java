package com.farm.controller;

import com.farm.dto.request.FinancialTransactionRequest;
import com.farm.dto.response.FinancialTransactionResponse;
import com.farm.service.FinancialTransactionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finance")
public class FinancialTransactionController {

    private final FinancialTransactionService financialTransactionService;

    public FinancialTransactionController(FinancialTransactionService financialTransactionService) {
        this.financialTransactionService = financialTransactionService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @GetMapping
    public ResponseEntity<List<FinancialTransactionResponse>> listTransactions() {
        return ResponseEntity.ok(financialTransactionService.listAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @GetMapping("/{id}")
    public ResponseEntity<FinancialTransactionResponse> getTransaction(@PathVariable Long id) {
        return ResponseEntity.ok(financialTransactionService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @PostMapping
    public ResponseEntity<FinancialTransactionResponse> createTransaction(
            @Valid @RequestBody FinancialTransactionRequest request) {
        return ResponseEntity.ok(financialTransactionService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @PutMapping("/{id}")
    public ResponseEntity<FinancialTransactionResponse> updateTransaction(@PathVariable Long id,
                                                                          @Valid @RequestBody FinancialTransactionRequest request) {
        return ResponseEntity.ok(financialTransactionService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        financialTransactionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
