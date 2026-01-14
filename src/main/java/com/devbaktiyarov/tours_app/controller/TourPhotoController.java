package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.service.TourPhotoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourPhotoController {

    private final TourPhotoService tourPhotoService;

    public TourPhotoController(TourPhotoService tourPhotoService) {
        this.tourPhotoService = tourPhotoService;
    }

    @PostMapping("/upload-photos")
    public ResponseEntity<List<String>> uploadPhoto(
            @RequestParam Long tourId,
            @RequestParam("files") MultipartFile[] files){
        try {
            List<String> urls = tourPhotoService.uploadPhoto(tourId, files);
            return ResponseEntity.ok(urls);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(List.of(e.getMessage()));
        }
    }

    @GetMapping("/{id}/photos")
    public ResponseEntity<List<String>> getTourPhotos(@PathVariable Long id) {
        try {
            List<String> urls = tourPhotoService.getPresignedPhotoUrlsByTour(id);
            return ResponseEntity.ok(urls);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(List.of("Ошибка: " + e.getMessage()));
        }
    }
}
