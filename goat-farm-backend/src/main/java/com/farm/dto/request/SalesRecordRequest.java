package com.farm.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class SalesRecordRequest {

    private Long goatId;

    @NotNull
    private LocalDate saleDate;

    private String buyerName;

    private String buyerContact;

    private Double salePrice;

    private Double weightAtSaleKg;

    private String remarks;

    public Long getGoatId() {
        return goatId;
    }

    public void setGoatId(Long goatId) {
        this.goatId = goatId;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getBuyerContact() {
        return buyerContact;
    }

    public void setBuyerContact(String buyerContact) {
        this.buyerContact = buyerContact;
    }

    public Double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(Double salePrice) {
        this.salePrice = salePrice;
    }

    public Double getWeightAtSaleKg() {
        return weightAtSaleKg;
    }

    public void setWeightAtSaleKg(Double weightAtSaleKg) {
        this.weightAtSaleKg = weightAtSaleKg;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
