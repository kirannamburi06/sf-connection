package com.kiran.SFConnection.service;

import com.kiran.SFConnection.dto.OrgResponseDTO;
import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.mapper.OrgMapper;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalesforceOrgService {

    private final SalesforceOrgRepository orgRepository;
    private final OrgMapper orgMapper;
    private final WebClient webClient = WebClient.create();

    public List<OrgResponseDTO> getAllOrgs() {

        return orgRepository.findAll().stream()
                .map(orgMapper::toDTO)
                .toList();

    }

    public void unregisterOrg(String orgName) {

        SalesforceOrg org = orgRepository.findByOrgName(orgName)
                .orElseThrow(() -> new RuntimeException("The requested org could not be found."));

        if(org.getStatus().equals("CONNECTED")) {
            revokeToken(org);
        }

        orgRepository.delete(org);

    }

    private void revokeToken(SalesforceOrg org) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("token", org.getRefreshToken());

        webClient.post()
                .uri(org.getAuthEndpoint() + "/services/oauth2/revoke")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
