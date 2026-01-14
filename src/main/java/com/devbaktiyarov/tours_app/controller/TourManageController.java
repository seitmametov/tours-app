package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.AddDepartureDatesDto;
import com.devbaktiyarov.tours_app.dto.CreateTourDto;
import com.devbaktiyarov.tours_app.dto.UpdateTourDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.TourManageService;
import com.devbaktiyarov.tours_app.service.security.AuthorizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/tours/manage")
@Tag(name = "API Управление турами", description = "Создание и редактирование туров")
public class TourManageController {

    private final TourManageService tourManageService;
    private final AuthorizationService authorizationService;

    
    @Operation(summary = "Создать тур с изображением")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CreateTourDto> createTour(
            @ModelAttribute CreateTourDto dto,
            @AuthenticationPrincipal User currentUser) {
        String tourAuthor = currentUser.getName();
        authorizationService.authorizeTourAuthor(tourAuthor);
        var tour = tourManageService.createTour(dto, tourAuthor);
        return ResponseEntity.ok(tour);
    }


    @Operation(summary = "Обновить тур с изображением")
    @PutMapping(path = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> updateTour(
            @PathVariable Long id,
            @ModelAttribute UpdateTourDto updateTourDto,
            @AuthenticationPrincipal User currentUser) {               
        String nickname = currentUser.getName();
        authorizationService.authorizeTourAuthor(nickname, id);
        tourManageService.updateTour(id, updateTourDto);
        return ResponseEntity.ok("Tour updated successfully");
    }


    @PostMapping("/{id}/add-dates")
    public ResponseEntity<Void> addDepartureDates(@PathVariable Long id,
                                                  @RequestBody AddDepartureDatesDto dto,
                                                  @AuthenticationPrincipal User currentUser) {      
        String nickname = currentUser.getName();
        authorizationService.authorizeTourAuthor(nickname, id);                       
        tourManageService.addDepartureDates(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).build(); 
    }
}


