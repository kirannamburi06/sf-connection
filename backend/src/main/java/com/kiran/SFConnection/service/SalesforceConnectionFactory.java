package com.kiran.SFConnection.service;

import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import com.sforce.soap.metadata.MetadataConnection;
import com.sforce.soap.partner.PartnerConnection;
import com.sforce.ws.ConnectionException;
import com.sforce.ws.ConnectorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalesforceConnectionFactory {

    private final SalesforceOrgRepository orgRepository;
    private final SalesforceTokenRefreshService tokenRefreshService;

    public PartnerConnection getPartnerConnection(String orgName) throws ConnectionException {

        SalesforceOrg org = orgRepository.findByOrgName(orgName)
                .orElseThrow(() -> new RuntimeException("The requested org could not be found."));

        String accessToken = tokenRefreshService.getAccessToken(org);

        ConnectorConfig config = new ConnectorConfig();

        config.setSessionId(accessToken);
        config.setServiceEndpoint(org.getInstanceUrl() + "/services/Soap/u/67.0");

        return new PartnerConnection(config);

    }

    public MetadataConnection getMetadataConnection(String orgName) throws ConnectionException {

        SalesforceOrg org = orgRepository.findByOrgName(orgName)
                .orElseThrow(() -> new RuntimeException("The requested org could not be found."));

        String accessToken = tokenRefreshService.getAccessToken(org);

        ConnectorConfig config = new ConnectorConfig();

        config.setSessionId(accessToken);
        config.setServiceEndpoint(org.getInstanceUrl() + "/services/Soap/m/67.0");

        return new MetadataConnection(config);

    }

}
