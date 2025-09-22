package com.example.auth_demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Slf4j
@Configuration
public class SecurityConfig {

    @Autowired
   private OAuth2LogoutService oAuth2LogoutService;

    @Autowired
    private OAuth2AuthorizedClientService authorizedClientService;

    @Bean
    public SecurityFilterChain oauth2SecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) -> requests
                .requestMatchers("/api/v1/public/*").permitAll()
                .requestMatchers("/api/v1/users").hasRole("ADMIN")
                .requestMatchers("/api/v1/users/me").hasAnyRole("ADMIN", "USER")
                .anyRequest().authenticated()
        );

        http.oauth2Login(oauth -> oauth
                .userInfoEndpoint(user -> user
                        .userService(customOAuth2UserService())
                )
                .defaultSuccessUrl("/api/v1/users/me")
        );

        http.oauth2Client(withDefaults());

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .addLogoutHandler((request, response, authentication) -> {
                    if (authentication instanceof OAuth2AuthenticationToken) {
                        OAuth2AuthenticationToken oauth2Token = (OAuth2AuthenticationToken) authentication;
                        String registrationId = oauth2Token.getAuthorizedClientRegistrationId();
                        OAuth2AuthorizedClient authorizedClient = authorizedClientService.loadAuthorizedClient(
                                registrationId, oauth2Token.getName());

                        if (authorizedClient != null && authorizedClient.getAccessToken() != null) {
                            String accessToken = authorizedClient.getAccessToken().getTokenValue();
                            log.info("User is logging out. Revoking access token: {}", accessToken);  // Логируем отзыв токена
                            oAuth2LogoutService.revokeAccessToken(accessToken);
                        }
                    }
                })
        );

        return http.build();
    }

    @Bean
    public CustomOAuth2UserService customOAuth2UserService() {
        return new CustomOAuth2UserService();
    }
}