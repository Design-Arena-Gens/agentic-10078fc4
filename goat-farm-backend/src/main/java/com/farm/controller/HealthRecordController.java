package com.farm.controller;

import com.farm.dto.request.HealthRecordRequest;
import com.farm.dto.response.HealthRecordResponse;
import com.farm.service.HealthRecordService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthRecordController {

    private final HealthRecordService healthRecordService;

    public HealthRecordController(HealthRecordService healthRecordService) {
        this.healthRecordService = healthRecordService;
    }

    @GetMapping
    public ResponseEntity<List<HealthRecordResponse>> listHealthRecords() {
        return ResponseEntity.ok(healthRecordService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HealthRecordResponse> getHealthRecord(@PathVariable Long id) {
        return ResponseEntity.ok(healthRecordService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','VETERINARIAN')")
    @PostMapping
    public ResponseEntity<HealthRecordResponse> createHealthRecord(@Valid @RequestBody HealthRecordRequest request) {
        return ResponseEntity.ok(healthRecordService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','VETERINARIAN')")
    @PutMapping("/{id}")
    public ResponseEntity<HealthRecordResponse> updateHealthRecord(@PathVariable Long id,
                                                                   @Valid @RequestBody HealthRecordRequest request) {
        return ResponseEntity.ok(healthRecordService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','VETERINARIAN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHealthRecord(@PathVariable Long id) {
        healthRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
