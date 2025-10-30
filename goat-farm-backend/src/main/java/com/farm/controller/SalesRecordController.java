package com.farm.controller;

import com.farm.dto.request.SalesRecordRequest;
import com.farm.dto.response.SalesRecordResponse;
import com.farm.service.SalesRecordService;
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
@RequestMapping("/api/sales")
public class SalesRecordController {

    private final SalesRecordService salesRecordService;

    public SalesRecordController(SalesRecordService salesRecordService) {
        this.salesRecordService = salesRecordService;
    }

    @GetMapping
    public ResponseEntity<List<SalesRecordResponse>> listSales() {
        return ResponseEntity.ok(salesRecordService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalesRecordResponse> getSale(@PathVariable Long id) {
        return ResponseEntity.ok(salesRecordService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER','ACCOUNTANT')")
    @PostMapping
    public ResponseEntity<SalesRecordResponse> createSale(@Valid @RequestBody SalesRecordRequest request) {
        return ResponseEntity.ok(salesRecordService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER','ACCOUNTANT')")
    @PutMapping("/{id}")
    public ResponseEntity<SalesRecordResponse> updateSale(@PathVariable Long id,
                                                          @Valid @RequestBody SalesRecordRequest request) {
        return ResponseEntity.ok(salesRecordService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER','ACCOUNTANT')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        salesRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
