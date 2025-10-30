package com.farm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Table(name = "inventory_items")
@jakarta.persistence.Entity
public class InventoryItem extends AuditableEntity {

    @Column(nullable = false, length = 120)
    private String itemName;

    @Column(length = 80)
    private String category;

    @Column(nullable = false)
    private Double quantity;

    @Column(length = 20)
    private String unit;

    @Column
    private Double reorderLevel;

    @Column(length = 120)
    private String supplier;

    private LocalDate lastPurchaseDate;

    private Double costPerUnit;

    @Column(length = 400)
    private String notes;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(Double reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public LocalDate getLastPurchaseDate() {
        return lastPurchaseDate;
    }

    public void setLastPurchaseDate(LocalDate lastPurchaseDate) {
        this.lastPurchaseDate = lastPurchaseDate;
    }

    public Double getCostPerUnit() {
        return costPerUnit;
    }

    public void setCostPerUnit(Double costPerUnit) {
        this.costPerUnit = costPerUnit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
