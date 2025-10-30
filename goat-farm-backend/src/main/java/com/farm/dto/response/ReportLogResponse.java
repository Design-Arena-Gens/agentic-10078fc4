package com.farm.dto.response;

import java.time.Instant;
import java.time.LocalDateTime;

public class ReportLogResponse {

    private Long id;
    private String referenceNo;
    private String reportName;
    private LocalDateTime generatedAt;
    private String generatedByUser;
    private String filters;
    private String downloadUrl;
    private Instant createdAt;
    private Instant updatedAt;

    public ReportLogResponse(Long id, String referenceNo, String reportName, LocalDateTime generatedAt,
                             String generatedByUser, String filters, String downloadUrl, Instant createdAt,
                             Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.reportName = reportName;
        this.generatedAt = generatedAt;
        this.generatedByUser = generatedByUser;
        this.filters = filters;
        this.downloadUrl = downloadUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public String getReportName() {
        return reportName;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public String getGeneratedByUser() {
        return generatedByUser;
    }

    public String getFilters() {
        return filters;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
