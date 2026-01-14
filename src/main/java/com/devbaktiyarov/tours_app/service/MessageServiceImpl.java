package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.entity.Chat;
import com.devbaktiyarov.tours_app.entity.ChatMessage;
import com.devbaktiyarov.tours_app.entity.Message;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.ChatMessageRepository;
import com.devbaktiyarov.tours_app.repository.ChatRepository;
import com.devbaktiyarov.tours_app.repository.MessageRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepo;
    private final UserRepository userRepo;
    private final ChatRepository chatRepo;
    private final ChatMessageRepository chatMessageRepo;
    private final FileStorageService fileStorage;

    public MessageServiceImpl(MessageRepository messageRepo, UserRepository userRepo, ChatRepository chatRepo, ChatMessageRepository chatMessageRepo, FileStorageService fileStorage) {
        this.messageRepo = messageRepo;
        this.userRepo = userRepo;
        this.chatRepo = chatRepo;
        this.chatMessageRepo = chatMessageRepo;
        this.fileStorage = fileStorage;
    }

    @Override
    public Message saveMessage(Long userId, Long chatId, String content, MultipartFile image) throws Exception {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
        Chat chat = chatRepo.findById(chatId)
                .orElseThrow(() -> new Exception("Chat not found"));

        String imageUrl = null;
        if (image != null && !image.isEmpty()) {
            imageUrl = fileStorage.uploadFile(image, "chat-images");
        }

        Message message = new Message();
        message.setSender(user);
        message.setChat(chat);
        message.setContent(content);
        message.setImageUrl(imageUrl);
        message.setCreatedAt(LocalDateTime.now());

        return messageRepo.save(message);
    }

    @Override
    public List<Message> getMessagesByChatId(Long chatId) {
        return messageRepo.findByChatId(chatId);
    }

    @Override
    public List<ChatMessage> getByChatId(Long chatId) {
        return chatMessageRepo.findByChatId(chatId);
    }
}

