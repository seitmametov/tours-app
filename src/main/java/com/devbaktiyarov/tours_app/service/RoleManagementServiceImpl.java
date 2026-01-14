package com.devbaktiyarov.tours_app.service;

import com.devbaktiyarov.tours_app.constant.RoleName;
import com.devbaktiyarov.tours_app.dto.RoleUpdateRequest;
import com.devbaktiyarov.tours_app.dto.UserRoleDto;
import com.devbaktiyarov.tours_app.entity.Role;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.mapper.UserRoleMapper;
import com.devbaktiyarov.tours_app.repository.RoleRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleManagementServiceImpl implements RoleManagementService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleMapper userRoleMapper;

    @Override
    public void assignRolesToUser(RoleUpdateRequest request) {

        User user = userRepository.findByNickname(request.getNickname())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.getNickname()));

        Set<Role> rolesToAdd = getRolesOrThrow(request.getRoleNames());

        user.getRoles().addAll(rolesToAdd);

        userRepository.save(user);
    }

    @Override
    public void removeRolesFromUser(RoleUpdateRequest request) {

        User user = userRepository.findByNickname(request.getNickname())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + request.getNickname()));

        Set<String> roleNamesToRemove = request.getRoleNames().stream()
                .map(RoleName::name)
                .collect(Collectors.toSet());

        Set<Role> rolesToRemove = user.getRoles().stream()
                .filter(role -> roleNamesToRemove.contains(role.getName()))
                .collect(Collectors.toSet());

        if (rolesToRemove.isEmpty()) {
            throw new IllegalArgumentException("The user does not have the specified roles");
        }

        user.getRoles().removeAll(rolesToRemove);
        userRepository.save(user);
    }

    private Set<Role> getRolesOrThrow(Set<RoleName> roleNames) {
        Set<String> roleNamesAsString = roleNames.stream()
                .map(RoleName::name)
                .collect(Collectors.toSet());

        Set<Role> roles = roleRepository.findByNameIn(roleNamesAsString);

        if (roles.size() != roleNamesAsString.size()) {
            throw new IllegalArgumentException("Some of the specified roles were not found");
        }

        return roles;
    }

    @Override
    public List<UserRoleDto> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(userRoleMapper::toDto)
                .collect(Collectors.toList());
        
    }
}
