package com.farm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Table(name = "report_logs")
@jakarta.persistence.Entity
public class ReportLog extends AuditableEntity {

    @Column(nullable = false, length = 120)
    private String reportName;

    @Column(nullable = false)
    private LocalDateTime generatedAt;

    @Column(nullable = false, length = 60)
    private String generatedByUser;

    @Column(length = 500)
    private String filters;

    @Column(length = 200)
    private String downloadUrl;

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getGeneratedByUser() {
        return generatedByUser;
    }

    public void setGeneratedByUser(String generatedByUser) {
        this.generatedByUser = generatedByUser;
    }

    public String getFilters() {
        return filters;
    }

    public void setFilters(String filters) {
        this.filters = filters;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }
}
