package com.kiran.SFConnection.service;

import com.kiran.SFConnection.config.SalesforceAppProperties;
import com.kiran.SFConnection.dto.OrgRegistrationRequestDTO;
import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalesforceOrgInitService {

    private final SalesforceOrgRepository orgRepository;
    private final SalesforceAppProperties salesforceProperties;

    private static final String REDIRECT_URI = "http://localhost:8080/oauth/callback";

    public String initiateRegistration(OrgRegistrationRequestDTO dto) {

        SalesforceOrg org = orgRepository.findByOrgName(dto.getOrgName())
                .orElseGet(SalesforceOrg::new);

        org.setOrgName(dto.getOrgName());
        org.setOrgType(dto.getOrgType());
        org.setAuthEndpoint(dto.getAuthEndpoint());
        org.setStatus("PENDING");

        orgRepository.save(org);

        return buildAuthorizeUrl(dto.getAuthEndpoint(), salesforceProperties.getConsumerKey(), dto.getOrgName());
    }

    private String buildAuthorizeUrl(String authEndpoint, String consumerKey, String orgName) {

        return authEndpoint + "/services/oauth2/authorize"
                + "?response_type=code"
                + "&client_id=" + consumerKey
                + "&redirect_uri=" + REDIRECT_URI
                + "&prompt=login"
                + "&state=" + orgName;
    }
}