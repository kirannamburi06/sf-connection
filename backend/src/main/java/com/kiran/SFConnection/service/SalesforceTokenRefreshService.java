package com.kiran.SFConnection.service;

import com.kiran.SFConnection.config.SalesforceProperties;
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

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SalesforceTokenRefreshService {

    private final WebClient webClient = WebClient.create();
    private final SalesforceOrgRepository orgRepository;
    private final SalesforceProperties salesforceProperties;

    public String getAccessToken(SalesforceOrg salesforceOrg) {


        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();

        formData.add("grant_type", "refresh_token");
        formData.add("client_id", salesforceProperties.getConsumerKey());
        formData.add("client_secret", salesforceProperties.getConsumerSecret());
        formData.add("refresh_token", salesforceOrg.getRefreshToken());

        Map response = webClient.post()
                .uri(salesforceOrg.getAuthEndpoint() + "/services/oauth2/token")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        String newRefreshToken = (String) response.get("refresh_token");

        if (newRefreshToken != null && !newRefreshToken.equals(salesforceOrg.getRefreshToken())) {
            salesforceOrg.setRefreshToken(newRefreshToken);
            orgRepository.save(salesforceOrg);
        }

        return (String) response.get("access_token");


    }

}
