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
import org.springframework.web.reactive.function.client.WebClientResponseException;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SalesforceOAuthCallbackService {

    private final WebClient webClient = WebClient.create();
    private final SalesforceOrgRepository orgRepository;
    private final SalesforceAppProperties salesforceProperties;

    private static final String REDIRECT_URI = "http://localhost:8080/oauth/callback";

    public void completeRegistration(String code, String orgName) {
        SalesforceOrg org = orgRepository.findByOrgName(orgName)
                .orElseThrow(() -> new RuntimeException("The registration could not be completed because the org is no longer pending."));

        Map response = exchangeCodeForTokens(code, org);

        org.setRefreshToken((String) response.get("refresh_token"));
        org.setInstanceUrl((String) response.get("instance_url"));
        org.setStatus("CONNECTED");
        orgRepository.save(org);

    }

    private Map exchangeCodeForTokens(String code, SalesforceOrg org) {

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();

        formData.add("grant_type", "authorization_code");
        formData.add("code", code);
        formData.add("client_id", salesforceProperties.getConsumerKey());
        formData.add("client_secret", salesforceProperties.getConsumerSecret());
        formData.add("redirect_uri", REDIRECT_URI);

        try {
            return webClient.post()
                    .uri(org.getAuthEndpoint() + "/services/oauth2/token")
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(BodyInserters.fromFormData(formData))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
        } catch (WebClientResponseException e) {
            log.warn("Salesforce token exchange failed with status {}", e.getStatusCode());
            throw e;
        }
    }
}