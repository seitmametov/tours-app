package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.ChatMessage;
import com.devbaktiyarov.tours_app.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepasitory;

    public ChatService(ChatMessageRepository chatMessageRepasitory) {
        this.chatMessageRepasitory = chatMessageRepasitory;
    }

    public ChatMessage save(ChatMessage chatMessage) {
        chatMessage.setCreatedAt(LocalDateTime.now());
        return chatMessageRepasitory.save(chatMessage);
    }
    public List<ChatMessage> getAllMessages() {
        return chatMessageRepasitory.findAll();
    }
    public void deleteAllMessages(Duration maxAge) {
        LocalDateTime threshold = LocalDateTime.now().minus(maxAge);
        List<ChatMessage> oldMessages = chatMessageRepasitory.findByCreatedAtBefore(threshold);
        chatMessageRepasitory.deleteAll(oldMessages);

    }
}
