package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.dto.RoleUpdateRequest;
import com.devbaktiyarov.tours_app.dto.UserRoleDto;
import java.util.List;

public interface RoleManagementService {
    void assignRolesToUser(RoleUpdateRequest request);
    void removeRolesFromUser(RoleUpdateRequest request);
    List<UserRoleDto> getAllRoles();
}