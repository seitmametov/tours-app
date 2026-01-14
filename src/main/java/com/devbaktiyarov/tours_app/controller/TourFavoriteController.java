package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.TourFavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/favorite-tours")
@Tag(name = "API Избранныe туры", description = "Добавление, удаление и просмотр избранных туров")
public class TourFavoriteController {

    private final TourFavoriteService tourFavoriteService;

    @PostMapping("/{tourId}")
    @Operation(
        summary = "Добавить тур в избранное",
        responses = {
            @ApiResponse(responseCode = "200", description = "Тур добавлен в избранное"),
            @ApiResponse(responseCode = "404", description = "Тур не найден")
        }
    )
    public ResponseEntity<String> addToFavorites(
            @AuthenticationPrincipal @Parameter(hidden = true) User currentUser,
            @PathVariable Long tourId) {
        tourFavoriteService.addToFavorites(currentUser, tourId);
        return ResponseEntity.ok("Тур добавлен в избранное");
    }

    @DeleteMapping("/{tourId}")
    @Operation(
        summary = "Удалить тур из избранного",
        responses = {
            @ApiResponse(responseCode = "200", description = "Тур удалён из избранного"),
            @ApiResponse(responseCode = "404", description = "Тур не найден")
        }
    )
    public ResponseEntity<String> removeFromFavorites(
            @AuthenticationPrincipal @Parameter(hidden = true) User currentUser,
            @PathVariable Long tourId) {
        tourFavoriteService.removeFromFavorites(currentUser, tourId);
        return ResponseEntity.ok("Тур удалён из избранного");
    }

    @GetMapping
    @Operation(
        summary = "Получить список избранных туров",
        responses = {
            @ApiResponse(responseCode = "200", description = "Список получен")
        }
    )
    public ResponseEntity<Set<TourDto>> getFavorites(
            @AuthenticationPrincipal @Parameter(hidden = true) User currentUser) {
        return ResponseEntity.ok(tourFavoriteService.getFavorites(currentUser));
    }
}
