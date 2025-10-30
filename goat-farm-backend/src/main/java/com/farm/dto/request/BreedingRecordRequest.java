package com.farm.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class BreedingRecordRequest {

    @NotNull
    private Long doeId;

    @NotNull
    private Long buckId;

    @NotNull
    private LocalDate breedingDate;

    private LocalDate expectedKiddingDate;

    private LocalDate actualKiddingDate;

    private Integer offspringCount;

    private String outcome;

    private String remarks;

    public Long getDoeId() {
        return doeId;
    }

    public void setDoeId(Long doeId) {
        this.doeId = doeId;
    }

    public Long getBuckId() {
        return buckId;
    }

    public void setBuckId(Long buckId) {
        this.buckId = buckId;
    }

    public LocalDate getBreedingDate() {
        return breedingDate;
    }

    public void setBreedingDate(LocalDate breedingDate) {
        this.breedingDate = breedingDate;
    }

    public LocalDate getExpectedKiddingDate() {
        return expectedKiddingDate;
    }

    public void setExpectedKiddingDate(LocalDate expectedKiddingDate) {
        this.expectedKiddingDate = expectedKiddingDate;
    }

    public LocalDate getActualKiddingDate() {
        return actualKiddingDate;
    }

    public void setActualKiddingDate(LocalDate actualKiddingDate) {
        this.actualKiddingDate = actualKiddingDate;
    }

    public Integer getOffspringCount() {
        return offspringCount;
    }

    public void setOffspringCount(Integer offspringCount) {
        this.offspringCount = offspringCount;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
