package com.farm.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public class SalesRecordResponse {

    private Long id;
    private String referenceNo;
    private Long goatId;
    private String goatTagId;
    private LocalDate saleDate;
    private String buyerName;
    private String buyerContact;
    private Double salePrice;
    private Double weightAtSaleKg;
    private String remarks;
    private Instant createdAt;
    private Instant updatedAt;

    public SalesRecordResponse(Long id, String referenceNo, Long goatId, String goatTagId, LocalDate saleDate,
                               String buyerName, String buyerContact, Double salePrice, Double weightAtSaleKg,
                               String remarks, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.goatId = goatId;
        this.goatTagId = goatTagId;
        this.saleDate = saleDate;
        this.buyerName = buyerName;
        this.buyerContact = buyerContact;
        this.salePrice = salePrice;
        this.weightAtSaleKg = weightAtSaleKg;
        this.remarks = remarks;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public Long getGoatId() {
        return goatId;
    }

    public String getGoatTagId() {
        return goatTagId;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getBuyerContact() {
        return buyerContact;
    }

    public Double getSalePrice() {
        return salePrice;
    }

    public Double getWeightAtSaleKg() {
        return weightAtSaleKg;
    }

    public String getRemarks() {
        return remarks;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
