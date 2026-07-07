package com.kiran.SFConnection.config;

import com.sforce.soap.partner.Connector;
import com.sforce.soap.partner.PartnerConnection;
import com.sforce.ws.ConnectionException;
import com.sforce.ws.ConnectorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SalesforceConfig {

    private final SalesforceProperties salesforceProperties;

    @Bean
    public PartnerConnection partnerConnection() throws ConnectionException {

        ConnectorConfig config = new ConnectorConfig();
        config.setUsername(salesforceProperties.getUsername());
        config.setPassword(salesforceProperties.getPassword());
        config.setAuthEndpoint(salesforceProperties.getAuthEndpoint());

        return Connector.newConnection(config);
    }

}
