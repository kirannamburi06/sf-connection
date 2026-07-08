package com.kiran.SFConnection.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "salesforce")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesforceProperties {

    private String username;
    private String password;
    private String authEndpoint;
    private String consumerKey;
    private String consumerSecret;
    private String securityToken;

}
