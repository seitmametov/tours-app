package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.UpdateTourDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface TourUpdateMapper {
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
        @Mapping(target = "id", ignore = true),
        @Mapping(target = "author", ignore = true),
        @Mapping(target = "averageRating", ignore = true),
        @Mapping(target = "dateCreated", ignore = true),
        @Mapping(target = "dateUpdated", ignore = true),
        @Mapping(target = "departureDates", ignore = true),
        @Mapping(target = "ratingCount", ignore = true),
        @Mapping(target = "imageName", ignore = true),
    })
    void updateTourFromDto(UpdateTourDto dto, @MappingTarget Tour tour);


}
