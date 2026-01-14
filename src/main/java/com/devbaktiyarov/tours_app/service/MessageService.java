package com.devbaktiyarov.tours_app.service;


import com.devbaktiyarov.tours_app.entity.ChatMessage;
import com.devbaktiyarov.tours_app.entity.Message;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface MessageService {
    Message saveMessage(Long userId, Long chatId, String content, MultipartFile image) throws Exception;
    List<Message> getMessagesByChatId(Long chatId);
    List<ChatMessage> getByChatId(Long chatId);

}
