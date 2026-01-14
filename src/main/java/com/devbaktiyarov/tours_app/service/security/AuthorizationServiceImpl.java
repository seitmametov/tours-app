package com.devbaktiyarov.tours_app.service.security;

import com.devbaktiyarov.tours_app.constant.RoleName;
import com.devbaktiyarov.tours_app.entity.Role;
import com.devbaktiyarov.tours_app.entity.Tour;
import com.devbaktiyarov.tours_app.entity.User;
import com.devbaktiyarov.tours_app.repository.TourRepository;
import com.devbaktiyarov.tours_app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizationServiceImpl implements AuthorizationService {

    private final UserRepository userRepository;
    private final TourRepository tourRepository;

    protected User getUserOrThrow(String nickname) {
        return userRepository.findByNickname(nickname)
                .orElseThrow(() ->  new AccessDeniedException("User not found"));
    }

    protected boolean hasRole(User user, RoleName roleName) {
        String roleNameStr = roleName.name();
        return user.getRoles().stream()
                .map(Role::getName)
                .anyMatch(role -> role.equalsIgnoreCase(roleNameStr));
    }

    @Override
    public void authorizeUser(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_USER)) {
            throw new AccessDeniedException("Access denied: requires USER role");
        }
    }

    @Override
    public void authorizeManager(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_MANAGER)) {
            throw new AccessDeniedException("Access denied: requires MANAGER role");
        }
    }

    @Override
    public void authorizeAdmin(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_ADMIN)) {
            throw new AccessDeniedException("Access denied: requires ADMIN role");
        }
    }

    @Override
    public void authorizeManagerOrAdmin(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_MANAGER) && !hasRole(user, RoleName.ROLE_ADMIN)) {
            throw new AccessDeniedException("Access denied: requires MANAGER or ADMIN role");
        }
    }

    @Override
    public void authorizeAdminOrSelf(String nickname, String targetNickname) {
        User user = getUserOrThrow(nickname);
        boolean isAdmin = hasRole(user, RoleName.ROLE_ADMIN);

        if (!isAdmin && !nickname.equalsIgnoreCase(targetNickname)) {
            throw new AccessDeniedException("Access denied: admin or owner only");
        }
    }

    @Override
    public void authorizeManagerOrSelf(String nickname, String targetNickname) {
        User user = getUserOrThrow(nickname);
        boolean isManager = hasRole(user, RoleName.ROLE_MANAGER);

        if (!isManager && !nickname.equalsIgnoreCase(targetNickname)) {
            throw new AccessDeniedException("Access denied: manager or owner only");
        }
    }

    @Override
    public void authorizeSelfOnly(String nickname, String targetNickname) {
        if (!nickname.equalsIgnoreCase(targetNickname)) {
            throw new AccessDeniedException("Access denied: self access only");
        }
    }

    @Override
    public void authorizeTourAuthor(String nickname, Long tourId) {
        User user = getUserOrThrow(nickname);

        if (!hasRole(user, RoleName.ROLE_TOUR_AUTHOR)) {
            throw new AccessDeniedException("Access denied: requires TOUR_AUTHOR role");
        }

        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new EntityNotFoundException("Tour not found with ID: " + tourId));

        if (!tour.getAuthor().getNickname().equals(nickname)) {
            throw new AccessDeniedException("Only the tour author can modify this tour");
        }
    }

    @Override
    public void authorizeTourAuthor(String nickname) {
        User user = getUserOrThrow(nickname);

        if (!hasRole(user, RoleName.ROLE_TOUR_AUTHOR)) {
            throw new AccessDeniedException("Access denied: requires TOUR_AUTHOR role");
        }
    }

    @Override
    public void authorizeGuide(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_GUIDE)) {
            throw new AccessDeniedException("Access denied: requires GUIDE role");
        }
    }

    @Override
    public void authorizeOwner(String nickname) {
        User user = getUserOrThrow(nickname);
        if (!hasRole(user, RoleName.ROLE_OWNER)) {
            throw new AccessDeniedException("Access denied: requires OWNER role");
        }
    }
}
