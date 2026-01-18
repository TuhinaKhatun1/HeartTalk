package com.hearttalk.hearttalk_backend.repository;

import com.hearttalk.hearttalk_backend.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findTop5ByUserEmailOrderByTimestampDesc(String userEmail);
}
