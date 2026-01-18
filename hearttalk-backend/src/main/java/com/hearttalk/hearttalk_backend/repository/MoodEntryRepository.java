package com.hearttalk.hearttalk_backend.repository;

import com.hearttalk.hearttalk_backend.model.MoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MoodEntryRepository extends JpaRepository<MoodEntry, Long> {

    List<MoodEntry> findByUserEmailOrderByTimestampDesc(String userEmail);
}
