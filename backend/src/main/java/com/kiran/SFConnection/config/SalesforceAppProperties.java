package com.kiran.SFConnection.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "salesforce.app")
@Getter
@Setter
public class SalesforceAppProperties {
    private String consumerKey;
    private String consumerSecret;
}