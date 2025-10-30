package com.farm.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public class InventoryItemResponse {

    private Long id;
    private String referenceNo;
    private String itemName;
    private String category;
    private Double quantity;
    private String unit;
    private Double reorderLevel;
    private String supplier;
    private LocalDate lastPurchaseDate;
    private Double costPerUnit;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;

    public InventoryItemResponse(Long id, String referenceNo, String itemName, String category, Double quantity,
                                 String unit, Double reorderLevel, String supplier, LocalDate lastPurchaseDate,
                                 Double costPerUnit, String notes, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
        this.reorderLevel = reorderLevel;
        this.supplier = supplier;
        this.lastPurchaseDate = lastPurchaseDate;
        this.costPerUnit = costPerUnit;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public Double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public Double getReorderLevel() {
        return reorderLevel;
    }

    public String getSupplier() {
        return supplier;
    }

    public LocalDate getLastPurchaseDate() {
        return lastPurchaseDate;
    }

    public Double getCostPerUnit() {
        return costPerUnit;
    }

    public String getNotes() {
        return notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
