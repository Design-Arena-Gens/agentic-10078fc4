package com.farm.service;

import com.farm.dto.response.AnalyticsSummaryResponse;
import com.farm.dto.response.ReportLogResponse;
import com.farm.entity.FinancialTransaction;
import com.farm.entity.Goat;
import com.farm.entity.ReportLog;
import com.farm.entity.enums.FinancialType;
import com.farm.entity.enums.Gender;
import com.farm.entity.enums.GoatStatus;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.FeedScheduleRepository;
import com.farm.repository.FinancialTransactionRepository;
import com.farm.repository.GoatRepository;
import com.farm.repository.HealthRecordRepository;
import com.farm.repository.ReportLogRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ReportService {

    private final GoatRepository goatRepository;
    private final FeedScheduleRepository feedScheduleRepository;
    private final HealthRecordRepository healthRecordRepository;
    private final FinancialTransactionRepository financialTransactionRepository;
    private final ReportLogRepository reportLogRepository;

    public ReportService(GoatRepository goatRepository,
                         FeedScheduleRepository feedScheduleRepository,
                         HealthRecordRepository healthRecordRepository,
                         FinancialTransactionRepository financialTransactionRepository,
                         ReportLogRepository reportLogRepository) {
        this.goatRepository = goatRepository;
        this.feedScheduleRepository = feedScheduleRepository;
        this.healthRecordRepository = healthRecordRepository;
        this.financialTransactionRepository = financialTransactionRepository;
        this.reportLogRepository = reportLogRepository;
    }

    public AnalyticsSummaryResponse analyticsSummary() {
        List<Goat> goats = goatRepository.findAll();
        long does = goats.stream().filter(goat -> goat.getGender() == Gender.FEMALE).count();
        long bucks = goats.stream().filter(goat -> goat.getGender() == Gender.MALE).count();
        long kids = goats.stream()
                .filter(goat -> goat.getBirthDate() != null && Period.between(goat.getBirthDate(), LocalDate.now()).getYears() < 1)
                .count();
        long pregnantDoes = goats.stream().filter(goat -> goat.getStatus() == GoatStatus.PREGNANT).count();

        List<FinancialTransaction> transactions = financialTransactionRepository.findAll();
        double income = transactions.stream()
                .filter(tx -> tx.getType() == FinancialType.INCOME)
                .mapToDouble(tx -> tx.getAmount() != null ? tx.getAmount() : 0.0)
                .sum();
        double expense = transactions.stream()
                .filter(tx -> tx.getType() == FinancialType.EXPENSE)
                .mapToDouble(tx -> tx.getAmount() != null ? tx.getAmount() : 0.0)
                .sum();

        LocalDate today = LocalDate.now();
        long upcomingFeed = feedScheduleRepository.findAll().stream()
                .filter(feed -> feed.getScheduleDate() != null && !feed.getScheduleDate().isBefore(today)
                        && !feed.getScheduleDate().isAfter(today.plusDays(7)))
                .count();

        long recentHealth = healthRecordRepository.findAll().stream()
                .filter(record -> record.getEventDate() != null && !record.getEventDate().isBefore(today.minusDays(30)))
                .count();

        return new AnalyticsSummaryResponse(
                goats.size(),
                does,
                bucks,
                kids,
                pregnantDoes,
                income,
                expense,
                income - expense,
                upcomingFeed,
                recentHealth);
    }

    public List<ReportLogResponse> listReportLogs() {
        return reportLogRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public ReportLogResponse logReport(String reportName, String generatedBy, String filters, String downloadUrl) {
        ReportLog log = new ReportLog();
        log.setReferenceNo(ReferenceGenerator.generate("REPORT"));
        log.setReportName(reportName);
        log.setGeneratedAt(LocalDateTime.now());
        log.setGeneratedByUser(generatedBy);
        log.setFilters(filters);
        log.setDownloadUrl(downloadUrl);
        return toResponse(reportLogRepository.save(log));
    }

    public ReportLogResponse getReportLog(Long id) {
        ReportLog log = reportLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report log not found for id " + id));
        return toResponse(log);
    }

    private ReportLogResponse toResponse(ReportLog log) {
        return new ReportLogResponse(
                log.getId(),
                log.getReferenceNo(),
                log.getReportName(),
                log.getGeneratedAt(),
                log.getGeneratedByUser(),
                log.getFilters(),
                log.getDownloadUrl(),
                log.getCreatedAt(),
                log.getUpdatedAt());
    }
}
