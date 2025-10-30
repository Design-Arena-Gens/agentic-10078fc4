package com.farm.service;

import com.farm.dto.request.SalesRecordRequest;
import com.farm.dto.response.SalesRecordResponse;
import com.farm.entity.Goat;
import com.farm.entity.SalesRecord;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.GoatRepository;
import com.farm.repository.SalesRecordRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SalesRecordService {

    private final SalesRecordRepository salesRecordRepository;
    private final GoatRepository goatRepository;

    public SalesRecordService(SalesRecordRepository salesRecordRepository, GoatRepository goatRepository) {
        this.salesRecordRepository = salesRecordRepository;
        this.goatRepository = goatRepository;
    }

    public List<SalesRecordResponse> listAll() {
        return salesRecordRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public SalesRecordResponse getById(Long id) {
        return salesRecordRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Sales record not found for id " + id));
    }

    public SalesRecordResponse create(SalesRecordRequest request) {
        SalesRecord record = new SalesRecord();
        applyRequest(record, request);
        record.setReferenceNo(ReferenceGenerator.generate("SALE"));
        return toResponse(salesRecordRepository.save(record));
    }

    public SalesRecordResponse update(Long id, SalesRecordRequest request) {
        SalesRecord record = salesRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sales record not found for id " + id));
        applyRequest(record, request);
        return toResponse(salesRecordRepository.save(record));
    }

    public void delete(Long id) {
        SalesRecord record = salesRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sales record not found for id " + id));
        salesRecordRepository.delete(record);
    }

    private void applyRequest(SalesRecord record, SalesRecordRequest request) {
        if (request.getGoatId() != null) {
            Goat goat = goatRepository.findById(request.getGoatId())
                    .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + request.getGoatId()));
            record.setGoat(goat);
        } else {
            record.setGoat(null);
        }
        record.setSaleDate(request.getSaleDate());
        record.setBuyerName(request.getBuyerName());
        record.setBuyerContact(request.getBuyerContact());
        record.setSalePrice(request.getSalePrice());
        record.setWeightAtSaleKg(request.getWeightAtSaleKg());
        record.setRemarks(request.getRemarks());
    }

    private SalesRecordResponse toResponse(SalesRecord record) {
        return new SalesRecordResponse(
                record.getId(),
                record.getReferenceNo(),
                record.getGoat() != null ? record.getGoat().getId() : null,
                record.getGoat() != null ? record.getGoat().getTagId() : null,
                record.getSaleDate(),
                record.getBuyerName(),
                record.getBuyerContact(),
                record.getSalePrice(),
                record.getWeightAtSaleKg(),
                record.getRemarks(),
                record.getCreatedAt(),
                record.getUpdatedAt());
    }
}
