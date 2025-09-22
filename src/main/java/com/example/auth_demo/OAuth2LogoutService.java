package com.example.auth_demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@Slf4j
public class OAuth2LogoutService {


    private static final String GOOGLE_LOGOUT_URL = "https://accounts.google.com/o/oauth2/revoke?token=";

    public void revokeAccessToken(String accessToken) {
        try {
            String url = GOOGLE_LOGOUT_URL + accessToken;
            log.info("Revoking access token: {}", accessToken);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();
            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            log.error("Error occurred while revoking access token: {}", accessToken, e);
        }
    }
}