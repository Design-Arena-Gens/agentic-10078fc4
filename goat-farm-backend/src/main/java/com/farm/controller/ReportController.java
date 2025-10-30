package com.farm.controller;

import com.farm.dto.request.ReportLogRequest;
import com.farm.dto.response.AnalyticsSummaryResponse;
import com.farm.dto.response.ReportLogResponse;
import com.farm.service.ReportService;
import com.farm.util.SecurityUtils;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public ResponseEntity<AnalyticsSummaryResponse> summary() {
        return ResponseEntity.ok(reportService.analyticsSummary());
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FARM_MANAGER')")
    @GetMapping("/logs")
    public ResponseEntity<List<ReportLogResponse>> logs() {
        return ResponseEntity.ok(reportService.listReportLogs());
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FARM_MANAGER')")
    @GetMapping("/logs/{id}")
    public ResponseEntity<ReportLogResponse> log(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.getReportLog(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','FARM_MANAGER')")
    @PostMapping("/logs")
    public ResponseEntity<ReportLogResponse> createLog(@Valid @RequestBody ReportLogRequest request) {
        return ResponseEntity.ok(reportService.logReport(
                request.getReportName(), SecurityUtils.currentUsername(), request.getFilters(), request.getDownloadUrl()));
    }
}
