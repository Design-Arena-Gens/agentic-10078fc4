package com.farm.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public class BreedingRecordResponse {

    private Long id;
    private String referenceNo;
    private Long doeId;
    private String doeTagId;
    private Long buckId;
    private String buckTagId;
    private LocalDate breedingDate;
    private LocalDate expectedKiddingDate;
    private LocalDate actualKiddingDate;
    private Integer offspringCount;
    private String outcome;
    private String remarks;
    private Instant createdAt;
    private Instant updatedAt;

    public BreedingRecordResponse(Long id, String referenceNo, Long doeId, String doeTagId, Long buckId,
                                  String buckTagId, LocalDate breedingDate, LocalDate expectedKiddingDate,
                                  LocalDate actualKiddingDate, Integer offspringCount, String outcome,
                                  String remarks, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.doeId = doeId;
        this.doeTagId = doeTagId;
        this.buckId = buckId;
        this.buckTagId = buckTagId;
        this.breedingDate = breedingDate;
        this.expectedKiddingDate = expectedKiddingDate;
        this.actualKiddingDate = actualKiddingDate;
        this.offspringCount = offspringCount;
        this.outcome = outcome;
        this.remarks = remarks;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public Long getDoeId() {
        return doeId;
    }

    public String getDoeTagId() {
        return doeTagId;
    }

    public Long getBuckId() {
        return buckId;
    }

    public String getBuckTagId() {
        return buckTagId;
    }

    public LocalDate getBreedingDate() {
        return breedingDate;
    }

    public LocalDate getExpectedKiddingDate() {
        return expectedKiddingDate;
    }

    public LocalDate getActualKiddingDate() {
        return actualKiddingDate;
    }

    public Integer getOffspringCount() {
        return offspringCount;
    }

    public String getOutcome() {
        return outcome;
    }

    public String getRemarks() {
        return remarks;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
