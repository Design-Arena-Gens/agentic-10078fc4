package com.farm.service;

import com.farm.dto.request.InventoryItemRequest;
import com.farm.dto.response.InventoryItemResponse;
import com.farm.entity.InventoryItem;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.InventoryItemRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class InventoryService {

    private final InventoryItemRepository inventoryItemRepository;

    public InventoryService(InventoryItemRepository inventoryItemRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
    }

    public List<InventoryItemResponse> listAll() {
        return inventoryItemRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public InventoryItemResponse getById(Long id) {
        return inventoryItemRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found for id " + id));
    }

    public InventoryItemResponse create(InventoryItemRequest request) {
        InventoryItem item = new InventoryItem();
        applyRequest(item, request);
        item.setReferenceNo(ReferenceGenerator.generate("INV"));
        return toResponse(inventoryItemRepository.save(item));
    }

    public InventoryItemResponse update(Long id, InventoryItemRequest request) {
        InventoryItem item = inventoryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found for id " + id));
        applyRequest(item, request);
        return toResponse(inventoryItemRepository.save(item));
    }

    public void delete(Long id) {
        InventoryItem item = inventoryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found for id " + id));
        inventoryItemRepository.delete(item);
    }

    private void applyRequest(InventoryItem item, InventoryItemRequest request) {
        item.setItemName(request.getItemName());
        item.setCategory(request.getCategory());
        item.setQuantity(request.getQuantity());
        item.setUnit(request.getUnit());
        item.setReorderLevel(request.getReorderLevel());
        item.setSupplier(request.getSupplier());
        item.setLastPurchaseDate(request.getLastPurchaseDate());
        item.setCostPerUnit(request.getCostPerUnit());
        item.setNotes(request.getNotes());
    }

    private InventoryItemResponse toResponse(InventoryItem item) {
        return new InventoryItemResponse(
                item.getId(),
                item.getReferenceNo(),
                item.getItemName(),
                item.getCategory(),
                item.getQuantity(),
                item.getUnit(),
                item.getReorderLevel(),
                item.getSupplier(),
                item.getLastPurchaseDate(),
                item.getCostPerUnit(),
                item.getNotes(),
                item.getCreatedAt(),
                item.getUpdatedAt());
    }
}
