package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.exception.FileStorageException;
import com.devbaktiyarov.tours_app.service.ImageStorageService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/files")
@Tag(name = "API Изображений", description = "Загрузка изображение и доступ к ним")
public class ImageController {

    private final ImageStorageService imageStorageService;

    @Operation(summary = "Загрузить изображение", description = "Загружает изображение на сервер и возвращает его имя")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String filename = imageStorageService.uploadFile(file);
            return ResponseEntity.ok(filename);
        } catch (FileStorageException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка загрузки: " + e.getMessage());
        }
    }

    @Operation(summary = "Получить ссылку на файл", description = "Генерирует cсылку для доступа к файлу в MinIO")
    @GetMapping("/view/{fileName}")
    public ResponseEntity<byte[]> viewImage(@PathVariable String fileName) {
        return imageStorageService.getFileAsResponse(fileName);
    }

}
