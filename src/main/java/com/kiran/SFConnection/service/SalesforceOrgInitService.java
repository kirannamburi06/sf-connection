package com.kiran.SFConnection.service;

import com.kiran.SFConnection.dto.OrgRegistrationRequestDTO;
import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalesforceOrgInitService {

    private final SalesforceOrgRepository orgRepository;

    private static final String REDIRECT_URI = "http://localhost:8080/oauth/callback";

    public String initiateRegistration(OrgRegistrationRequestDTO dto) {

        if(orgRepository.existsByOrgName(dto.getOrgName())){
            throw new RuntimeException("Org already registered");
        }

        SalesforceOrg org = new SalesforceOrg();

        org.setOrgName(dto.getOrgName());
        org.setOrgType(dto.getOrgType());
        org.setAuthEndpoint(dto.getAuthEndpoint());
        org.setConsumerKey(dto.getConsumerKey());
        org.setConsumerSecret(dto.getConsumerSecret());
        org.setStatus("PENDING");

        orgRepository.save(org);

        return buildAuthorizeUrl(dto.getAuthEndpoint(), dto.getConsumerKey(), dto.getOrgName());
    }

    private String buildAuthorizeUrl(String authEndpoint, String consumerKey, String orgName) {

        return authEndpoint + "/services/oauth2/authorize"
                + "?response_type=code"
                + "&client_id=" + consumerKey
                + "&redirect_uri=" + REDIRECT_URI
                + "&state=" + orgName;
    }
}