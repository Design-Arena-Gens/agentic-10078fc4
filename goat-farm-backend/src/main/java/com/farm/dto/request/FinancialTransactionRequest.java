package com.farm.dto.request;

import com.farm.entity.enums.FinancialType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class FinancialTransactionRequest {

    @NotNull
    private FinancialType type;

    @NotNull
    private LocalDate transactionDate;

    @NotNull
    private Double amount;

    private String category;

    private String description;

    private String counterparty;

    public FinancialType getType() {
        return type;
    }

    public void setType(FinancialType type) {
        this.type = type;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }
}
