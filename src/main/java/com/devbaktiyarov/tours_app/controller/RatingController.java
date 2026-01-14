package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.GuideRatingDto;
import com.devbaktiyarov.tours_app.dto.RatingRequest;
import com.devbaktiyarov.tours_app.dto.TourRatingDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.GuideRatingServiceImpl;
import com.devbaktiyarov.tours_app.service.TourRatingServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Tag(name = "API Рейтингов и отзывов", description = "Оценки туров и гидов")
@RestController
@RequestMapping("/v1/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final TourRatingServiceImpl tourRatingService;
    private final GuideRatingServiceImpl guideRatingService;

    @Operation(summary = "Оценить тур", description = "Добавить или обновить оценку для указанного тура")
    @PostMapping("/tours/{tourId}")
    public ResponseEntity<Void> rateTour(@PathVariable Long tourId,
                                         @RequestBody RatingRequest request,
                                         @AuthenticationPrincipal User currentUser) {
        tourRatingService.addOrUpdateRating(currentUser.getId(), tourId, request.getRating(), request.getComment());
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Получить все оценки туров", description = "Получить список всех оценок для туров")
    @GetMapping("/tours")
    public ResponseEntity<List<TourRatingDto>> getAllTourRatings() {
        List<TourRatingDto> ratings = tourRatingService.getTourRatings();
        return ResponseEntity.ok(ratings);
    }


    @Operation(summary = "Оценить гида", description = "Добавить или обновить оценку для указанного гида")
    @PostMapping("/guides/{guideId}")
    public ResponseEntity<Void> postMethodName(@PathVariable Long guideId,
                                 @RequestBody RatingRequest request,
                                 @AuthenticationPrincipal User currentUser) {
        
        guideRatingService.addOrUpdateRating(currentUser.getId(), guideId, request.getRating(), request.getComment());
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Получить все оценки гидов", description = "Получить список всех оценок для гидов")
    @GetMapping("/guides")
    public ResponseEntity<List<GuideRatingDto>> getAllGuideRatings() {   
        List<GuideRatingDto> ratings = guideRatingService.getGuideRatings();
        return ResponseEntity.ok(ratings);
    }


    @Operation(summary = "Получить оценки гида по ID", description = "Получить список оценок для конкретного гида по его ID")
    @GetMapping("/guides/{guideId}")   
    public ResponseEntity<List<GuideRatingDto>> getRatingsByGuideId(@PathVariable Long guideId) {
        List<GuideRatingDto> ratings = guideRatingService.getRatingsByGuideId(guideId);
        return ResponseEntity.ok(ratings);
    }

    @Operation(summary = "Получить оценки тура по ID", description = "Получить список оценок для конкретного тура по его ID")
    @GetMapping("/tours/{tourId}")      
    public ResponseEntity<List<TourRatingDto>> getRatingsByTourId(@PathVariable Long tourId) {
        List<TourRatingDto> ratings = tourRatingService.getRatingsByTourId(tourId);
        return ResponseEntity.ok(ratings);
    }
    

}
