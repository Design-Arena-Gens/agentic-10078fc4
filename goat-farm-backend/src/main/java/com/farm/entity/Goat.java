package com.farm.entity;

import com.farm.entity.enums.Gender;
import com.farm.entity.enums.GoatStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Table(name = "goats")
@jakarta.persistence.Entity
public class Goat extends AuditableEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String tagId;

    @Column(nullable = false, length = 50)
    private String breed;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Gender gender;

    private LocalDate birthDate;

    private Double weightKg;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GoatStatus status = GoatStatus.ACTIVE;

    @Column(length = 50)
    private String sireTagId;

    @Column(length = 50)
    private String damTagId;

    @Column(length = 120)
    private String location;

    @Column(length = 500)
    private String notes;

    public String getTagId() {
        return tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(Double weightKg) {
        this.weightKg = weightKg;
    }

    public GoatStatus getStatus() {
        return status;
    }

    public void setStatus(GoatStatus status) {
        this.status = status;
    }

    public String getSireTagId() {
        return sireTagId;
    }

    public void setSireTagId(String sireTagId) {
        this.sireTagId = sireTagId;
    }

    public String getDamTagId() {
        return damTagId;
    }

    public void setDamTagId(String damTagId) {
        this.damTagId = damTagId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
