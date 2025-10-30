package com.farm.service;

import com.farm.dto.request.GoatRequest;
import com.farm.dto.response.GoatResponse;
import com.farm.entity.Goat;
import com.farm.exception.BadRequestException;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.GoatRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class GoatService {

    private final GoatRepository goatRepository;

    public GoatService(GoatRepository goatRepository) {
        this.goatRepository = goatRepository;
    }

    public List<GoatResponse> listAll() {
        return goatRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public GoatResponse getById(Long id) {
        return goatRepository.findById(id).map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + id));
    }

    public GoatResponse create(GoatRequest request) {
        if (goatRepository.existsByTagId(request.getTagId())) {
            throw new BadRequestException("Goat tag already exists: " + request.getTagId());
        }
        Goat goat = new Goat();
        applyRequest(goat, request);
        goat.setReferenceNo(ReferenceGenerator.generate("GOAT"));
        Goat saved = goatRepository.save(goat);
        return toResponse(saved);
    }

    public GoatResponse update(Long id, GoatRequest request) {
        Goat goat = goatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + id));
        if (!goat.getTagId().equals(request.getTagId()) && goatRepository.existsByTagId(request.getTagId())) {
            throw new BadRequestException("Goat tag already exists: " + request.getTagId());
        }
        applyRequest(goat, request);
        return toResponse(goatRepository.save(goat));
    }

    public void delete(Long id) {
        Goat goat = goatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + id));
        goatRepository.delete(goat);
    }

    private void applyRequest(Goat goat, GoatRequest request) {
        goat.setTagId(request.getTagId());
        goat.setBreed(request.getBreed());
        goat.setGender(request.getGender());
        goat.setBirthDate(request.getBirthDate());
        goat.setWeightKg(request.getWeightKg());
        if (request.getStatus() != null) {
            goat.setStatus(request.getStatus());
        }
        goat.setSireTagId(request.getSireTagId());
        goat.setDamTagId(request.getDamTagId());
        goat.setLocation(request.getLocation());
        goat.setNotes(request.getNotes());
    }

    private GoatResponse toResponse(Goat goat) {
        return new GoatResponse(
                goat.getId(),
                goat.getReferenceNo(),
                goat.getTagId(),
                goat.getBreed(),
                goat.getGender(),
                goat.getBirthDate(),
                goat.getWeightKg(),
                goat.getStatus(),
                goat.getSireTagId(),
                goat.getDamTagId(),
                goat.getLocation(),
                goat.getNotes(),
                goat.getCreatedAt(),
                goat.getUpdatedAt());
    }
}
