package com.farm.service;

import com.farm.dto.request.HealthRecordRequest;
import com.farm.dto.response.HealthRecordResponse;
import com.farm.entity.Goat;
import com.farm.entity.HealthRecord;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.GoatRepository;
import com.farm.repository.HealthRecordRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class HealthRecordService {

    private final HealthRecordRepository healthRecordRepository;
    private final GoatRepository goatRepository;

    public HealthRecordService(HealthRecordRepository healthRecordRepository, GoatRepository goatRepository) {
        this.healthRecordRepository = healthRecordRepository;
        this.goatRepository = goatRepository;
    }

    public List<HealthRecordResponse> listAll() {
        return healthRecordRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public HealthRecordResponse getById(Long id) {
        return healthRecordRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Health record not found for id " + id));
    }

    public HealthRecordResponse create(HealthRecordRequest request) {
        HealthRecord record = new HealthRecord();
        applyRequest(record, request);
        record.setReferenceNo(ReferenceGenerator.generate("HEALTH"));
        return toResponse(healthRecordRepository.save(record));
    }

    public HealthRecordResponse update(Long id, HealthRecordRequest request) {
        HealthRecord record = healthRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Health record not found for id " + id));
        applyRequest(record, request);
        return toResponse(healthRecordRepository.save(record));
    }

    public void delete(Long id) {
        HealthRecord record = healthRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Health record not found for id " + id));
        healthRecordRepository.delete(record);
    }

    private void applyRequest(HealthRecord record, HealthRecordRequest request) {
        Goat goat = goatRepository.findById(request.getGoatId())
                .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + request.getGoatId()));
        record.setGoat(goat);
        record.setEventDate(request.getEventDate());
        record.setEventType(request.getEventType());
        record.setDescription(request.getDescription());
        record.setMedication(request.getMedication());
        record.setVeterinarian(request.getVeterinarian());
        record.setCost(request.getCost());
        record.setOutcome(request.getOutcome());
    }

    private HealthRecordResponse toResponse(HealthRecord record) {
        return new HealthRecordResponse(
                record.getId(),
                record.getReferenceNo(),
                record.getGoat().getId(),
                record.getGoat().getTagId(),
                record.getEventDate(),
                record.getEventType(),
                record.getDescription(),
                record.getMedication(),
                record.getVeterinarian(),
                record.getCost(),
                record.getOutcome(),
                record.getCreatedAt(),
                record.getUpdatedAt());
    }
}
