package com.devbaktiyarov.tours_app.controller.security;

import com.devbaktiyarov.tours_app.dto.RoleUpdateRequest;
import com.devbaktiyarov.tours_app.dto.UserRoleDto;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.service.RoleManagementService;
import com.devbaktiyarov.tours_app.service.security.AuthorizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/api/admin")
@Tag(name = "API Админ | управление ролями", description = "Эндпоинты для управления ролями пользователей администратором")
public class AdminController {

    private final AuthorizationService authorizationService;
    private final RoleManagementService roleManagementService;

    @Operation(summary = "Назначить роли пользователю", description = "Добавляет указанные роли пользователю, не удаляя существующие", responses = {
            @ApiResponse(responseCode = "200", description = "Роли успешно назначены"),
            @ApiResponse(responseCode = "400", description = "Некорректный запрос или пользователь/роли не найдены")
    })
    @PostMapping("/assign-roles")
    public ResponseEntity<?> assignRoles(@RequestBody RoleUpdateRequest request, @AuthenticationPrincipal User currentUser) {
        String adminNickname = currentUser.getNickname();
        authorizationService.authorizeAdmin(adminNickname);

        try {
            roleManagementService.assignRolesToUser(request);
            return ResponseEntity.ok("Роли пользователя успешно обновлены");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @Operation(summary = "Удалить роли у пользователя", description = "Удаляет указанные роли у пользователя", responses = {
            @ApiResponse(responseCode = "200", description = "Роли успешно удалены"),
            @ApiResponse(responseCode = "400", description = "Некорректный запрос или пользователь/роли не найдены")
    })
    @PostMapping("/remove-roles")
    public ResponseEntity<?> removeRoles(@RequestBody RoleUpdateRequest request, @AuthenticationPrincipal User currentUser) {
        String adminNickname = currentUser.getNickname();
        authorizationService.authorizeAdmin(adminNickname);

        try {
            roleManagementService.removeRolesFromUser(request);
            return ResponseEntity.ok("Роли успешно удалены");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @Operation(summary = "Получить список всех ролей", description = "Возвращает список всех доступных ролей в системе", responses = {
            @ApiResponse(responseCode = "200", description = "Список ролей успешно получен"),
            @ApiResponse(responseCode = "500", description = "Ошибка сервера")
    })
    @GetMapping("/roles")
    public ResponseEntity<List<UserRoleDto>> getAllRoles(@AuthenticationPrincipal User currentUser) {
        String adminNickname = currentUser.getNickname();
        authorizationService.authorizeAdmin(adminNickname);
        return ResponseEntity.ok(roleManagementService.getAllRoles());
    }
}
