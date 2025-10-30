package com.farm.dto.response;

import com.farm.entity.enums.HealthEventType;
import java.time.Instant;
import java.time.LocalDate;

public class HealthRecordResponse {

    private Long id;
    private String referenceNo;
    private Long goatId;
    private String goatTagId;
    private LocalDate eventDate;
    private HealthEventType eventType;
    private String description;
    private String medication;
    private String veterinarian;
    private Double cost;
    private String outcome;
    private Instant createdAt;
    private Instant updatedAt;

    public HealthRecordResponse(Long id, String referenceNo, Long goatId, String goatTagId, LocalDate eventDate,
                                HealthEventType eventType, String description, String medication, String veterinarian,
                                Double cost, String outcome, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.goatId = goatId;
        this.goatTagId = goatTagId;
        this.eventDate = eventDate;
        this.eventType = eventType;
        this.description = description;
        this.medication = medication;
        this.veterinarian = veterinarian;
        this.cost = cost;
        this.outcome = outcome;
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

    public LocalDate getEventDate() {
        return eventDate;
    }

    public HealthEventType getEventType() {
        return eventType;
    }

    public String getDescription() {
        return description;
    }

    public String getMedication() {
        return medication;
    }

    public String getVeterinarian() {
        return veterinarian;
    }

    public Double getCost() {
        return cost;
    }

    public String getOutcome() {
        return outcome;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
