package com.kiran.SFConnection.service;

import com.kiran.SFConnection.config.SalesforceProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SalesforceOAuthTokenService {

    private final WebClient webClient = WebClient.create();
    private final SalesforceProperties salesforceProperties;

    public Map<String, String> getAccessToken() {

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();

        formData.add("grant_type", "password");
        formData.add("client_id", salesforceProperties.getConsumerKey());
        formData.add("client_secret", salesforceProperties.getConsumerSecret());
        formData.add("username", salesforceProperties.getUsername());
        formData.add("password", salesforceProperties.getPassword() + salesforceProperties.getSecurityToken());

        Map response = webClient.post()
                .uri(salesforceProperties.getAuthEndpoint())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        return Map.of(
                "accessToken", (String) response.get("access_token"),
                "instanceUrl", (String) response.get("instance_url")
        );
    }

}
