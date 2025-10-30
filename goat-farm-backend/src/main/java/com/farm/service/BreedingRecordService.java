package com.farm.service;

import com.farm.dto.request.BreedingRecordRequest;
import com.farm.dto.response.BreedingRecordResponse;
import com.farm.entity.BreedingRecord;
import com.farm.entity.Goat;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.BreedingRecordRepository;
import com.farm.repository.GoatRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class BreedingRecordService {

    private final BreedingRecordRepository breedingRecordRepository;
    private final GoatRepository goatRepository;

    public BreedingRecordService(BreedingRecordRepository breedingRecordRepository, GoatRepository goatRepository) {
        this.breedingRecordRepository = breedingRecordRepository;
        this.goatRepository = goatRepository;
    }

    public List<BreedingRecordResponse> listAll() {
        return breedingRecordRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public BreedingRecordResponse getById(Long id) {
        return breedingRecordRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Breeding record not found for id " + id));
    }

    public BreedingRecordResponse create(BreedingRecordRequest request) {
        BreedingRecord record = new BreedingRecord();
        applyRequest(record, request);
        record.setReferenceNo(ReferenceGenerator.generate("BREED"));
        return toResponse(breedingRecordRepository.save(record));
    }

    public BreedingRecordResponse update(Long id, BreedingRecordRequest request) {
        BreedingRecord record = breedingRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Breeding record not found for id " + id));
        applyRequest(record, request);
        return toResponse(breedingRecordRepository.save(record));
    }

    public void delete(Long id) {
        BreedingRecord record = breedingRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Breeding record not found for id " + id));
        breedingRecordRepository.delete(record);
    }

    private void applyRequest(BreedingRecord record, BreedingRecordRequest request) {
        Goat doe = goatRepository.findById(request.getDoeId())
                .orElseThrow(() -> new ResourceNotFoundException("Doe not found for id " + request.getDoeId()));
        Goat buck = goatRepository.findById(request.getBuckId())
                .orElseThrow(() -> new ResourceNotFoundException("Buck not found for id " + request.getBuckId()));
        record.setDoe(doe);
        record.setBuck(buck);
        record.setBreedingDate(request.getBreedingDate());
        record.setExpectedKiddingDate(request.getExpectedKiddingDate());
        record.setActualKiddingDate(request.getActualKiddingDate());
        record.setOffspringCount(request.getOffspringCount());
        record.setOutcome(request.getOutcome());
        record.setRemarks(request.getRemarks());
    }

    private BreedingRecordResponse toResponse(BreedingRecord record) {
        return new BreedingRecordResponse(
                record.getId(),
                record.getReferenceNo(),
                record.getDoe().getId(),
                record.getDoe().getTagId(),
                record.getBuck().getId(),
                record.getBuck().getTagId(),
                record.getBreedingDate(),
                record.getExpectedKiddingDate(),
                record.getActualKiddingDate(),
                record.getOffspringCount(),
                record.getOutcome(),
                record.getRemarks(),
                record.getCreatedAt(),
                record.getUpdatedAt());
    }
}
