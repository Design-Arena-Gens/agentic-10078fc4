package com.farm.repository;

import com.farm.entity.Goat;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoatRepository extends JpaRepository<Goat, Long> {

    Optional<Goat> findByTagId(String tagId);

    boolean existsByTagId(String tagId);
}
