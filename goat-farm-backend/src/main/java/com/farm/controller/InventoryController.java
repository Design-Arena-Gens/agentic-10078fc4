package com.farm.controller;

import com.farm.dto.request.InventoryItemRequest;
import com.farm.dto.response.InventoryItemResponse;
import com.farm.service.InventoryService;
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
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryItemResponse>> listInventory() {
        return ResponseEntity.ok(inventoryService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryItemResponse> getInventoryItem(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PostMapping
    public ResponseEntity<InventoryItemResponse> createInventoryItem(@Valid @RequestBody InventoryItemRequest request) {
        return ResponseEntity.ok(inventoryService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<InventoryItemResponse> updateInventoryItem(@PathVariable Long id,
                                                                     @Valid @RequestBody InventoryItemRequest request) {
        return ResponseEntity.ok(inventoryService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventoryItem(@PathVariable Long id) {
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
