package com.farm.repository;

import com.farm.entity.FeedSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedScheduleRepository extends JpaRepository<FeedSchedule, Long> {
}
