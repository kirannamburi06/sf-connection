package com.kiran.SFConnection.config;

import com.kiran.SFConnection.service.SalesforceOAuthTokenService;
import com.sforce.soap.partner.Connector;
import com.sforce.soap.partner.PartnerConnection;
import com.sforce.ws.ConnectionException;
import com.sforce.ws.ConnectorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class SalesforceConfig {

    private final SalesforceProperties salesforceProperties;
    private final SalesforceOAuthTokenService oAuthTokenService;

    @Bean
    public PartnerConnection partnerConnection() throws ConnectionException {

        Map<String, String> tokenInfo = oAuthTokenService.getAccessToken();

        ConnectorConfig config = new ConnectorConfig();

        config.setSessionId(tokenInfo.get("accessToken"));
        config.setServiceEndpoint(tokenInfo.get("instanceUrl") + "/services/Soap/u/67.0");

        return new PartnerConnection(config);
    }

}
