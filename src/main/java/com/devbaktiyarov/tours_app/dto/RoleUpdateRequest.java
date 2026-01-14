package com.devbaktiyarov.tours_app.dto;

import com.devbaktiyarov.tours_app.constant.RoleName;
import java.util.Set;
import lombok.Data;

@Data
public class RoleUpdateRequest {
    private String nickname;
    private Set<RoleName> roleNames;
}
