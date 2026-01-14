package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.dto.GuideDetailsDto;
import com.devbaktiyarov.tours_app.service.GuideService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/guides")
@Tag(name = "API гидов", description = "Эндпоинты для получения информации о гидах")
public class GuideController {

    private final GuideService guideService;

    
    @Operation(summary = "Получить всех гидов (с пагинацией и сортировкой или без)", description = "Если указаны параметры page и size, возвращается страница гидов. Иначе — список всех гидов.")
    @ApiResponse(responseCode = "200", description = "Список успешно получен")
    @GetMapping
    public ResponseEntity<?> getAllGuides(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false, defaultValue = "id,desc") String sort) {

        return ResponseEntity.ok(guideService.getAllGuides(page, size, sort));
    }

    @Operation(summary = "Получить гида по Id", description = "Возвращает информацию о гиде по его уникальному идентификатору.")
    @ApiResponse(responseCode = "200", description = "Гид успешно найден")
    @GetMapping("/id/{id}")
    public ResponseEntity<GuideDetailsDto> getGuideById(@PathVariable Long id) {
        return ResponseEntity.ok(guideService.getGuideById(id));
    }

    @Operation(summary = "Получить гида по никнейму", description = "Возвращает информацию о гиде по его никнейму.")
    @ApiResponse(responseCode = "200", description = "Гид успешно найден")
    @GetMapping("/nickname/{nickname}")
    public ResponseEntity<GuideDetailsDto> getGuideByNickname(@PathVariable String nickname) {
        return ResponseEntity.ok(guideService.getGuideByNickname(nickname));
    }


}
