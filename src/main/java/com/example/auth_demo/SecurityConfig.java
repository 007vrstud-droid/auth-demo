package com.example.auth_demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
//@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain oauth2SecurityFilterChain(HttpSecurity http) throws Exception {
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
        return http.build();
    }

    @Bean
    CustomOAuth2UserService customOAuth2UserService() {
        return new CustomOAuth2UserService();
    }

}
