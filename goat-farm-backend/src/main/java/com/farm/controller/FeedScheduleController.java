package com.farm.controller;

import com.farm.dto.request.FeedScheduleRequest;
import com.farm.dto.response.FeedScheduleResponse;
import com.farm.service.FeedScheduleService;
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
@RequestMapping("/api/feed")
public class FeedScheduleController {

    private final FeedScheduleService feedScheduleService;

    public FeedScheduleController(FeedScheduleService feedScheduleService) {
        this.feedScheduleService = feedScheduleService;
    }

    @GetMapping
    public ResponseEntity<List<FeedScheduleResponse>> listFeedSchedules() {
        return ResponseEntity.ok(feedScheduleService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeedScheduleResponse> getFeedSchedule(@PathVariable Long id) {
        return ResponseEntity.ok(feedScheduleService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PostMapping
    public ResponseEntity<FeedScheduleResponse> createFeedSchedule(@Valid @RequestBody FeedScheduleRequest request) {
        return ResponseEntity.ok(feedScheduleService.create(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @PutMapping("/{id}")
    public ResponseEntity<FeedScheduleResponse> updateFeedSchedule(@PathVariable Long id,
                                                                   @Valid @RequestBody FeedScheduleRequest request) {
        return ResponseEntity.ok(feedScheduleService.update(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FARM_MANAGER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedSchedule(@PathVariable Long id) {
        feedScheduleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
