package com.kiran.SFConnection.service;

import com.kiran.SFConnection.config.SalesforceAppProperties;
import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class SalesforceTokenRefreshService {

    private final WebClient webClient = WebClient.create();
    private final SalesforceOrgRepository orgRepository;
    private final Map<String, CachedToken> tokenCache = new ConcurrentHashMap<>();
    private final SalesforceAppProperties salesforceAppProperties;

    private record CachedToken(String accessToken, Instant expiresAt) {}

    public synchronized String getAccessToken(SalesforceOrg org) {
        CachedToken cached = tokenCache.get(org.getOrgName());
        if (cached != null && Instant.now().isBefore(cached.expiresAt())) {
            return cached.accessToken();
        }

        String newAccessToken = exchangeRefreshToken(org);
        tokenCache.put(org.getOrgName(), new CachedToken(newAccessToken, Instant.now().plusSeconds(1800)));
        return newAccessToken;
    }

    private String exchangeRefreshToken(SalesforceOrg org) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "refresh_token");
        formData.add("client_id", salesforceAppProperties.getConsumerKey());
        formData.add("client_secret", salesforceAppProperties.getConsumerSecret());
        formData.add("refresh_token", org.getRefreshToken());

        Map response = webClient.post()
                .uri(org.getAuthEndpoint() + "/services/oauth2/token")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        String newRefreshToken = (String) response.get("refresh_token");
        if (newRefreshToken != null && !newRefreshToken.equals(org.getRefreshToken())) {
            org.setRefreshToken(newRefreshToken);
            orgRepository.save(org);
        }

        return (String) response.get("access_token");
    }
}
