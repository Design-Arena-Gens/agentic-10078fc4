package com.farm.dto.response;

import com.farm.entity.enums.FinancialType;
import java.time.Instant;
import java.time.LocalDate;

public class FinancialTransactionResponse {

    private Long id;
    private String referenceNo;
    private FinancialType type;
    private LocalDate transactionDate;
    private Double amount;
    private String category;
    private String description;
    private String counterparty;
    private Instant createdAt;
    private Instant updatedAt;

    public FinancialTransactionResponse(Long id, String referenceNo, FinancialType type, LocalDate transactionDate,
                                        Double amount, String category, String description, String counterparty,
                                        Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.type = type;
        this.transactionDate = transactionDate;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public FinancialType getType() {
        return type;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
