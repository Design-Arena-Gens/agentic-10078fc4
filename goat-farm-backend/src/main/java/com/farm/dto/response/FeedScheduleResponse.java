package com.farm.dto.response;

import com.farm.entity.enums.FeedCategory;
import java.time.Instant;
import java.time.LocalDate;

public class FeedScheduleResponse {

    private Long id;
    private String referenceNo;
    private Long goatId;
    private String goatTagId;
    private FeedCategory category;
    private String feedName;
    private LocalDate scheduleDate;
    private String timeOfDay;
    private Double quantityKg;
    private String unit;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;

    public FeedScheduleResponse(Long id, String referenceNo, Long goatId, String goatTagId, FeedCategory category,
                                String feedName, LocalDate scheduleDate, String timeOfDay, Double quantityKg,
                                String unit, String notes, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.goatId = goatId;
        this.goatTagId = goatTagId;
        this.category = category;
        this.feedName = feedName;
        this.scheduleDate = scheduleDate;
        this.timeOfDay = timeOfDay;
        this.quantityKg = quantityKg;
        this.unit = unit;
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

    public Long getGoatId() {
        return goatId;
    }

    public String getGoatTagId() {
        return goatTagId;
    }

    public FeedCategory getCategory() {
        return category;
    }

    public String getFeedName() {
        return feedName;
    }

    public LocalDate getScheduleDate() {
        return scheduleDate;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public Double getQuantityKg() {
        return quantityKg;
    }

    public String getUnit() {
        return unit;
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
