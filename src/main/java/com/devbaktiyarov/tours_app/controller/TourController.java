package com.devbaktiyarov.tours_app.controller;

import com.devbaktiyarov.tours_app.service.TourService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.devbaktiyarov.tours_app.dto.DetailedTourDto;
import com.devbaktiyarov.tours_app.dto.TourDto;
import com.devbaktiyarov.tours_app.dto.TourFilterDto;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/tours")
@Tag(name = "API туров", description = "Управление турами")
public class TourController {

    private final TourService tourService;

    @GetMapping
    @Operation(summary = "Получить все туры (с пагинацией и сортировкой или без)", description = "Если указаны параметры page и size, возвращается страница туров. Иначе — список всех туров.")
    @ApiResponse(responseCode = "200", description = "Список успешно получен")
    public ResponseEntity<?> getAllTours(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false, defaultValue = "averageRating,desc") String sort) {

        return ResponseEntity.ok(tourService.getAllTours(page, size, sort));
    }

    @Operation(summary = "Фильтрация туров", description = "Возвращает список туров, отфильтрованных по заданным критериям")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список отфильтрованных туров успешно получен"),
            @ApiResponse(responseCode = "400", description = "Некорректные параметры фильтрации"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/filter")
    public List<TourDto> filterTours(@RequestBody TourFilterDto filterDto) {
        return tourService.getFilteredTours(filterDto);
    }

    @Operation(summary = "Получить индивидуальные туры", description = "Возвращает список индивидуальных туров")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список индивидуальных туров успешно получен"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping("/individual")
    public ResponseEntity<List<TourDto>> getIndividualTours() {
        List<TourDto> tours = tourService.getIndividualTours();
        return ResponseEntity.ok(tours);
    }


    @Operation(summary = "Получить детальную информацию о туре", description = "Возвращает детальную информацию о туре по его ID")
    @ApiResponses(value = {    
            @ApiResponse(responseCode = "200", description = "Детальная информация о туре успешно получена"),
            @ApiResponse(responseCode = "404", description = "Тур не найден")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DetailedTourDto> getDetailedTourById(@PathVariable Long id  ) {
        DetailedTourDto detailedTour = tourService.getDetailedTourById(id);
        return ResponseEntity.ok(detailedTour);
    }
}
