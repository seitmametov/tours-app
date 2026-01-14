package com.devbaktiyarov.tours_app.dto;

import com.devbaktiyarov.tours_app.constant.Difficulty;
import com.devbaktiyarov.tours_app.constant.Region;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTourDto {

    @Schema(description = "Идентификатор автора тура", example = "45")
    private Long authorId;

    @Schema(description = "Название тура", example = "Путешествие по горам")
    private String title;

    @Schema(description = "Описание тура", example = "Трёхдневный поход по живописным местам")
    private String description;

    @Schema(description = "Стоимость тура", example = "15000.00")
    private BigDecimal price;

    @Schema(description = "Длительность тура в днях", example = "3")
    private Short duration;

    @Schema(description = "Количество свободных мест", example = "12")
    private Integer placesLeft;

    @Schema(description = "Место встречи участников", example = "Центральная площадь")
    private String meetingPoint;

    @Schema(description = "Минимальный допустимый возраст", example = "12")
    private Byte ageLimit;

    @Schema(description = "Включён ли гид в тур", example = "true")
    private Boolean guideIncluded;

    @Schema(description = "Включено ли проживание", example = "true")
    private Boolean withAccommodation;

    @Schema(description = "Включено ли питание", example = "true")
    private Boolean withFood;

    @Schema(description = "Максимальный размер группы", example = "15")
    private Short maxGroupSize;

    @Schema(description = "Сложность тура", example = "EASY")
    private Difficulty difficulty;

    @Schema(description = "Регион тура", example = "CHUY")
    private Region region;

    private MultipartFile image;

    @Schema(description = "Список дат отправления в формате yyyy-MM-dd HH:mm", 
        example = "[\"2025-08-01 09:00\", \"2025-08-03 14:30\"]")
    private List<String> departureDates;

}
