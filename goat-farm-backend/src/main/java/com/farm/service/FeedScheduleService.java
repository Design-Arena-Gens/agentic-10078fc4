package com.farm.service;

import com.farm.dto.request.FeedScheduleRequest;
import com.farm.dto.response.FeedScheduleResponse;
import com.farm.entity.FeedSchedule;
import com.farm.entity.Goat;
import com.farm.exception.ResourceNotFoundException;
import com.farm.repository.FeedScheduleRepository;
import com.farm.repository.GoatRepository;
import com.farm.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class FeedScheduleService {

    private final FeedScheduleRepository feedScheduleRepository;
    private final GoatRepository goatRepository;

    public FeedScheduleService(FeedScheduleRepository feedScheduleRepository, GoatRepository goatRepository) {
        this.feedScheduleRepository = feedScheduleRepository;
        this.goatRepository = goatRepository;
    }

    public List<FeedScheduleResponse> listAll() {
        return feedScheduleRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public FeedScheduleResponse getById(Long id) {
        return feedScheduleRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Feed schedule not found for id " + id));
    }

    public FeedScheduleResponse create(FeedScheduleRequest request) {
        FeedSchedule schedule = new FeedSchedule();
        applyRequest(schedule, request);
        schedule.setReferenceNo(ReferenceGenerator.generate("FEED"));
        return toResponse(feedScheduleRepository.save(schedule));
    }

    public FeedScheduleResponse update(Long id, FeedScheduleRequest request) {
        FeedSchedule schedule = feedScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feed schedule not found for id " + id));
        applyRequest(schedule, request);
        return toResponse(feedScheduleRepository.save(schedule));
    }

    public void delete(Long id) {
        FeedSchedule schedule = feedScheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feed schedule not found for id " + id));
        feedScheduleRepository.delete(schedule);
    }

    private void applyRequest(FeedSchedule schedule, FeedScheduleRequest request) {
        if (request.getGoatId() != null) {
            Goat goat = goatRepository.findById(request.getGoatId())
                    .orElseThrow(() -> new ResourceNotFoundException("Goat not found for id " + request.getGoatId()));
            schedule.setGoat(goat);
        } else {
            schedule.setGoat(null);
        }
        schedule.setCategory(request.getCategory());
        schedule.setFeedName(request.getFeedName());
        schedule.setScheduleDate(request.getScheduleDate());
        schedule.setTimeOfDay(request.getTimeOfDay());
        schedule.setQuantityKg(request.getQuantityKg());
        schedule.setUnit(request.getUnit());
        schedule.setNotes(request.getNotes());
    }

    private FeedScheduleResponse toResponse(FeedSchedule schedule) {
        return new FeedScheduleResponse(
                schedule.getId(),
                schedule.getReferenceNo(),
                schedule.getGoat() != null ? schedule.getGoat().getId() : null,
                schedule.getGoat() != null ? schedule.getGoat().getTagId() : null,
                schedule.getCategory(),
                schedule.getFeedName(),
                schedule.getScheduleDate(),
                schedule.getTimeOfDay(),
                schedule.getQuantityKg(),
                schedule.getUnit(),
                schedule.getNotes(),
                schedule.getCreatedAt(),
                schedule.getUpdatedAt());
    }
}
