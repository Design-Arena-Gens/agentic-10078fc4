package com.farm.controller;

import com.farm.dto.request.BreedingRecordRequest;
import com.farm.dto.response.BreedingRecordResponse;
import com.farm.service.BreedingRecordService;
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
@RequestMapping("/api/breeding")
public class BreedingRecordController {

    private final BreedingRecordService breedingRecordService;

    public BreedingRecordController(BreedingRecordService breedingRecordService) {
        this.breedingRecordService = breedingRecordService;
    }

    @GetMapping
    public ResponseEntity<List<BreedingRecordResponse>> listBreeding() {
        return ResponseEntity.ok(breedingRecordService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BreedingRecordResponse> getRecord(@PathVariable Long id) {
        return ResponseEntity.ok(breedingRecordService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PostMapping
    public ResponseEntity<BreedingRecordResponse> createRecord(@Valid @RequestBody BreedingRecordRequest request) {
        return ResponseEntity.ok(breedingRecordService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<BreedingRecordResponse> updateRecord(@PathVariable Long id,
                                                               @Valid @RequestBody BreedingRecordRequest request) {
        return ResponseEntity.ok(breedingRecordService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        breedingRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
