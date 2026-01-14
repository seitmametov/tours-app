package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.Chat;
import com.devbaktiyarov.tours_app.entity.ChatMessage;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.ChatMessageRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import com.devbaktiyarov.tours_app.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatMessageService {



    @Autowired
    private ChatMessageRepository messageRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ChatRepository chatRepo;

    @Autowired
    private FileStorageService fileService;

    public ChatMessage saveMessage(String content, MultipartFile image, Long userId, Long chatId) throws Exception {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new RuntimeException("Chat not found"));

        ChatMessage message = new ChatMessage();
        message.setContent(content);
        message.getUser(user);
        message.setChat(chat);
        message.setCreatedAt(LocalDateTime.now());

        if (image != null && !image.isEmpty()) {
            String imageUrl = fileService.uploadFile(image, "chat-images");
            message.setImageUrl(imageUrl);
        }

        return messageRepo.save(message);
    }

    @Scheduled(cron = "0 0 0 * * ?") // каждый день в полночь
    public void cleanupOldMessages() {
        LocalDateTime weekAgo = LocalDateTime.now().minusDays(7);
        List<ChatMessage> oldMessages = messageRepo.findByCreatedAtBefore(weekAgo);

        for (ChatMessage message : oldMessages) {
            if (message.getImageUrl() != null) {
                fileService.deleteFileFromUrl(message.getImageUrl());
            }
        }
        messageRepo.deleteAll(oldMessages);
    }

}