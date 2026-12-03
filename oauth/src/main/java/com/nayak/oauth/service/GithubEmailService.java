package com.nayak.oauth.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class GithubEmailService {

    private final RestClient restClient = RestClient.create();

    public String getPrimaryEmail(String accessToken) {

        List<Map<String, Object>> emails = restClient.get()
                .uri("https://api.github.com/user/emails")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .header(HttpHeaders.ACCEPT, "application/vnd.github+json")
                .retrieve()
                .body(List.class);

        if (emails == null) {
            return null;
        }

        for (Map<String, Object> email : emails) {
            Boolean primary = (Boolean) email.get("primary");
            Boolean verified = (Boolean) email.get("verified");

            if (Boolean.TRUE.equals(primary) && Boolean.TRUE.equals(verified)) {
                return (String) email.get("email");
            }
        }

        return null;
    }
}