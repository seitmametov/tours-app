package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.entity.ChatMessage;
import com.devbaktiyarov.tours_app.service.MessageService;
import com.devbaktiyarov.tours_app.dto.ChatMessageDto;
import com.devbaktiyarov.tours_app.repository.ChatMessageRepository;
import com.devbaktiyarov.tours_app.service.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/messages/")
public class ChatMessageController {

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private ChatMessageRepository messageRepo;

    @Autowired
    private MessageService messageService;

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<?> sendMessage(
            @RequestParam("content") String content,
            @RequestParam("userId") Long userId,
            @RequestParam("chatId") Long chatId,
            @RequestPart(value = "image", required = false) MultipartFile image
    ) {
        try {
            ChatMessage message = chatMessageService.saveMessage(content, image, userId, chatId);
            return ResponseEntity.ok(message);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping("/chat/{chatId}")
    public List<ChatMessageDto> getMessagesByChatId(@PathVariable Long chatId) {
        List<ChatMessage> messages = messageService.getByChatId(chatId);
        return messages.stream()
                .map(m -> new ChatMessageDto(
                        m.getId(),
                        m.getContent(),
                        m.getImageUrl(),
                        m.getChat().getId(),
                        m.getCreatedAt()))
                .collect(Collectors.toList());
    }

}


