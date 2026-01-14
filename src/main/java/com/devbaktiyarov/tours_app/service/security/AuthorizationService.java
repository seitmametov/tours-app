package com.devbaktiyarov.tours_app.service.security;


public interface AuthorizationService {

    void authorizeUser(String nickname);

    void authorizeManager(String nickname);

    void authorizeAdmin(String nickname);

    void authorizeManagerOrAdmin(String nickname);

    void authorizeAdminOrSelf(String nickname, String targetNickname);

    void authorizeManagerOrSelf(String nickname, String targetNickname);

    void authorizeSelfOnly(String nickname, String targetNickname);

    void authorizeTourAuthor(String nickname, Long tourId);
    
    void authorizeTourAuthor(String nickname);

    void authorizeGuide(String nickname);

    void authorizeOwner(String nickname);

}
