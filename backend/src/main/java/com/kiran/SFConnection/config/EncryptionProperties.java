package com.kiran.SFConnection.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "salesforce.encryption")
@Getter
@Setter
public class EncryptionProperties {

    private String secretKey;

}

