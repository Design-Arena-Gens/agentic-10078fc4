package com.farm.entity;

import com.farm.entity.enums.FeedCategory;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Table(name = "feed_schedules")
@jakarta.persistence.Entity
public class FeedSchedule extends AuditableEntity {

    @ManyToOne
    @JoinColumn(name = "goat_id")
    private Goat goat;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private FeedCategory category;

    @Column(nullable = false, length = 100)
    private String feedName;

    @Column(nullable = false)
    private LocalDate scheduleDate;

    @Column(length = 20)
    private String timeOfDay;

    private Double quantityKg;

    @Column(length = 20)
    private String unit;

    @Column(length = 400)
    private String notes;

    public Goat getGoat() {
        return goat;
    }

    public void setGoat(Goat goat) {
        this.goat = goat;
    }

    public FeedCategory getCategory() {
        return category;
    }

    public void setCategory(FeedCategory category) {
        this.category = category;
    }

    public String getFeedName() {
        return feedName;
    }

    public void setFeedName(String feedName) {
        this.feedName = feedName;
    }

    public LocalDate getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(LocalDate scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public Double getQuantityKg() {
        return quantityKg;
    }

    public void setQuantityKg(Double quantityKg) {
        this.quantityKg = quantityKg;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
