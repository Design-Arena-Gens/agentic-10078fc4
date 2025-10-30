package com.farm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Table(name = "breeding_records")
@jakarta.persistence.Entity
public class BreedingRecord extends AuditableEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "doe_id")
    private Goat doe;

    @ManyToOne(optional = false)
    @JoinColumn(name = "buck_id")
    private Goat buck;

    @Column(nullable = false)
    private LocalDate breedingDate;

    private LocalDate expectedKiddingDate;

    private LocalDate actualKiddingDate;

    @Column
    private Integer offspringCount;

    @Column(length = 100)
    private String outcome;

    @Column(length = 400)
    private String remarks;

    public Goat getDoe() {
        return doe;
    }

    public void setDoe(Goat doe) {
        this.doe = doe;
    }

    public Goat getBuck() {
        return buck;
    }

    public void setBuck(Goat buck) {
        this.buck = buck;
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
