package com.farm.service;

import com.farm.dto.request.FinancialTransactionRequest;
import com.farm.dto.response.FinancialTransactionResponse;
import com.farm.entity.FinancialTransaction;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.FinancialTransactionRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class FinancialTransactionService {

    private final FinancialTransactionRepository financialTransactionRepository;

    public FinancialTransactionService(FinancialTransactionRepository financialTransactionRepository) {
        this.financialTransactionRepository = financialTransactionRepository;
    }

    public List<FinancialTransactionResponse> listAll() {
        return financialTransactionRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public FinancialTransactionResponse getById(Long id) {
        return financialTransactionRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found for id " + id));
    }

    public FinancialTransactionResponse create(FinancialTransactionRequest request) {
        FinancialTransaction transaction = new FinancialTransaction();
        applyRequest(transaction, request);
        transaction.setReferenceNo(ReferenceGenerator.generate("FIN"));
        return toResponse(financialTransactionRepository.save(transaction));
    }

    public FinancialTransactionResponse update(Long id, FinancialTransactionRequest request) {
        FinancialTransaction transaction = financialTransactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found for id " + id));
        applyRequest(transaction, request);
        return toResponse(financialTransactionRepository.save(transaction));
    }

    public void delete(Long id) {
        FinancialTransaction transaction = financialTransactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found for id " + id));
        financialTransactionRepository.delete(transaction);
    }

    private void applyRequest(FinancialTransaction transaction, FinancialTransactionRequest request) {
        transaction.setType(request.getType());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setAmount(request.getAmount());
        transaction.setCategory(request.getCategory());
        transaction.setDescription(request.getDescription());
        transaction.setCounterparty(request.getCounterparty());
    }

    private FinancialTransactionResponse toResponse(FinancialTransaction transaction) {
        return new FinancialTransactionResponse(
                transaction.getId(),
                transaction.getReferenceNo(),
                transaction.getType(),
                transaction.getTransactionDate(),
                transaction.getAmount(),
                transaction.getCategory(),
                transaction.getDescription(),
                transaction.getCounterparty(),
                transaction.getCreatedAt(),
                transaction.getUpdatedAt());
    }
}
