package com.devbaktiyarov.tours_app.repository;

import com.devbaktiyarov.tours_app.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByChatId(Long chatId);
    List<ChatMessage> findByCreatedAtBefore(LocalDateTime dateTime);

}