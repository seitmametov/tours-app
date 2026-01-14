package com.devbaktiyarov.tours_app.dto;

import com.devbaktiyarov.tours_app.constant.Difficulty;
import com.devbaktiyarov.tours_app.constant.Region;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;

@Data
public class UpdateTourDto {
@Schema(description = "Название тура", example = "Поездка на Иссык-Куль")
    private String title;

    @Schema(description = "Описание тура", example = "Увлекательное путешествие на озеро Иссык-Куль")
    private String description;

    @Schema(description = "Стоимость тура в сомах", example = "15000")
    private BigDecimal price;

    @Schema(description = "Длительность тура в днях", example = "3")
    private Short duration;

    @Schema(description = "Количество доступных мест", example = "12")
    private Integer placesLeft;

    @Schema(description = "Место сбора группы", example = "Площадь Ала-Тоо, Бишкек")
    private String meetingPoint;

    @Schema(description = "Минимальный возраст для участия", example = "12")
    private Byte ageLimit;

    @Schema(description = "Включён ли гид в тур", example = "true")
    private Boolean guideIncluded;

    @Schema(description = "Включено ли проживание", example = "true")
    private Boolean withAccommodation;

    @Schema(description = "Включено ли питание", example = "true")
    private Boolean withFood;

    @Schema(description = "Максимальный размер группы", example = "15")
    private Short maxGroupSize;

    @Schema(description = "Сложность тура", example = "MEDIUM")
    private Difficulty difficulty;

    @Schema(description = "Регион проведения тура", example = "ISSYK_KUL")
    private Region region;

    private MultipartFile image;

    @Schema(description = "Список дат отправления в формате yyyy-MM-dd HH:mm",
        example = "[\"2025-08-01 09:00\", \"2025-08-03 14:30\"]")
    private List<String> departureDates;
}
