package com.devbaktiyarov.tours_app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.devbaktiyarov.tours_app.dto.ReviewCreateDto;
import com.devbaktiyarov.tours_app.dto.ReviewDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.ReviewService;
import com.devbaktiyarov.tours_app.service.security.AuthorizationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/reviews")
@Tag(name = "API отзывов на сервис", description = "Управление отзывами на сервис")
public class ReviewController {
 
    private final ReviewService reviewService;
    private final AuthorizationService authorizationService;

    @Operation(summary = "Получить список всех отзывов")
    @ApiResponse(responseCode = "200", description = "Успешное получение списка отзывов")
    @GetMapping
    public ResponseEntity<List<ReviewDto>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }


    @Operation(
        summary = "Добавить отзыв",
        description = "Только авторизованный пользователь может оставить отзыв"
    )
    @PostMapping
    public ResponseEntity<ReviewDto> addReview(@RequestBody ReviewCreateDto reviewCreateDto,
                                               @AuthenticationPrincipal User currentUser) {
        var nickname = currentUser.getNickname();
        authorizationService.authorizeUser(nickname);
        ReviewDto savedReview = reviewService.addReview(reviewCreateDto, nickname);
        return ResponseEntity.ok(savedReview);
    }
    
}
