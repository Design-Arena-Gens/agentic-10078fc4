package com.farm.controller;

import com.farm.dto.request.GoatRequest;
import com.farm.dto.response.GoatResponse;
import com.farm.service.GoatService;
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
@RequestMapping("/api/goats")
public class GoatController {

    private final GoatService goatService;

    public GoatController(GoatService goatService) {
        this.goatService = goatService;
    }

    @GetMapping
    public ResponseEntity<List<GoatResponse>> listGoats() {
        return ResponseEntity.ok(goatService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GoatResponse> getGoat(@PathVariable Long id) {
        return ResponseEntity.ok(goatService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PostMapping
    public ResponseEntity<GoatResponse> createGoat(@Valid @RequestBody GoatRequest request) {
        return ResponseEntity.ok(goatService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<GoatResponse> updateGoat(@PathVariable Long id,
                                                   @Valid @RequestBody GoatRequest request) {
        return ResponseEntity.ok(goatService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoat(@PathVariable Long id) {
        goatService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
