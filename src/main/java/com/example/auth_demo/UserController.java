package com.example.auth_demo;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/v1/users/me")
//    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public OAuth2User getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        return principal;
    }

    @GetMapping("/api/v1/users")
//    @PreAuthorize("hasRole('ADMIN')")
    public String getAllUsersInfo() {
        return "Информация обо всех пользователях";
    }

    @GetMapping("/api/v1/public/info")
    public String getPublicInfo() {
        return "Общедоступная информация";
    }
}
