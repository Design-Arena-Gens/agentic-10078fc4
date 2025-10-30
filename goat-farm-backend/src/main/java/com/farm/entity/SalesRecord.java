package com.farm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Table(name = "sales_records")
@jakarta.persistence.Entity
public class SalesRecord extends AuditableEntity {

    @ManyToOne
    @JoinColumn(name = "goat_id")
    private Goat goat;

    @Column(nullable = false)
    private LocalDate saleDate;

    @Column(length = 120)
    private String buyerName;

    @Column(length = 40)
    private String buyerContact;

    private Double salePrice;

    private Double weightAtSaleKg;

    @Column(length = 400)
    private String remarks;

    public Goat getGoat() {
        return goat;
    }

    public void setGoat(Goat goat) {
        this.goat = goat;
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
