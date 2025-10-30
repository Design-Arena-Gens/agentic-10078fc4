package com.farm.dto.response;

import com.farm.entity.enums.Gender;
import com.farm.entity.enums.GoatStatus;
import java.time.Instant;
import java.time.LocalDate;

public class GoatResponse {

    private Long id;
    private String referenceNo;
    private String tagId;
    private String breed;
    private Gender gender;
    private LocalDate birthDate;
    private Double weightKg;
    private GoatStatus status;
    private String sireTagId;
    private String damTagId;
    private String location;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;

    public GoatResponse(Long id, String referenceNo, String tagId, String breed, Gender gender, LocalDate birthDate,
                        Double weightKg, GoatStatus status, String sireTagId, String damTagId, String location,
                        String notes, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.tagId = tagId;
        this.breed = breed;
        this.gender = gender;
        this.birthDate = birthDate;
        this.weightKg = weightKg;
        this.status = status;
        this.sireTagId = sireTagId;
        this.damTagId = damTagId;
        this.location = location;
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

    public String getTagId() {
        return tagId;
    }

    public String getBreed() {
        return breed;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Double getWeightKg() {
        return weightKg;
    }

    public GoatStatus getStatus() {
        return status;
    }

    public String getSireTagId() {
        return sireTagId;
    }

    public String getDamTagId() {
        return damTagId;
    }

    public String getLocation() {
        return location;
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
