package com.devbaktiyarov.tours_app.mapper;

import com.devbaktiyarov.tours_app.dto.UserRoleDto;
import com.devbaktiyarov.tours_app.entity.Role;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserRoleMapper {
    UserRoleDto toDto(Role userRole);
}
