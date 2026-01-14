package com.devbaktiyarov.tours_app.dto;

import java.time.LocalDateTime;

public class ChatMessageDto {
    private Long id;
    private String content;
    private String imageUrl;
    private Long chatId;
    private LocalDateTime createdAt;

    public ChatMessageDto(Long id, String content, String imageUrl, Long chatId, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.imageUrl = imageUrl;
        this.chatId = chatId;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
