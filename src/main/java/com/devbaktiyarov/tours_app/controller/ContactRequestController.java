package com.devbaktiyarov.tours_app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devbaktiyarov.tours_app.dto.ContactRequestDto;
import com.devbaktiyarov.tours_app.service.ContactRequestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;


@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/contact-requests")
@Tag(name = "API обратной связи", description = "Обработка запросов на обратную связь")
public class ContactRequestController {

    private final ContactRequestService service;

    @Operation(summary = "Создать запрос на обратную связь")
    @ApiResponse(responseCode = "201", description = "Запрос успешно создан")
    @PostMapping
    public ResponseEntity<ContactRequestDto> createContactRequest(@RequestBody ContactRequestDto dto) {
        ContactRequestDto savedRequest = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRequest);
    }

    @Operation(summary = "Получить все запросы на обратную связь")
    @ApiResponse(responseCode = "200", description = "Список запросов успешно получен")
    @GetMapping
    public ResponseEntity<List<ContactRequestDto>> getAllContactRequests() {
        return ResponseEntity.ok(service.findAll());
    }
    
}
