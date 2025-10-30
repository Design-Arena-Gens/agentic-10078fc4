package com.farm.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ReportLogRequest {

    @NotBlank
    private String reportName;

    private String filters;

    private String downloadUrl;

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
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
