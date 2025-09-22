package com.example.auth_demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class UserController {

    @GetMapping("/api/v1/users/me")
    public OAuth2User getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        log.info("Fetching user info for: {}", (Object) principal.getAttribute("email"));
        return principal;
    }

    @GetMapping("/api/v1/users")
    public String getAllUsersInfo() {
        log.info("Fetching all users info");
        return "Информация обо всех пользователях";
    }

    @GetMapping("/api/v1/public/info")
    public String getPublicInfo() {
        log.info("Fetching public info");
        return "Общедоступная информация";
    }
}