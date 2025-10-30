package com.farm.dto.request;

import com.farm.entity.enums.Gender;
import com.farm.entity.enums.GoatStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class GoatRequest {

    @NotBlank
    private String tagId;

    @NotBlank
    private String breed;

    @NotNull
    private Gender gender;

    private LocalDate birthDate;

    private Double weightKg;

    private GoatStatus status = GoatStatus.ACTIVE;

    private String sireTagId;

    private String damTagId;

    private String location;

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
