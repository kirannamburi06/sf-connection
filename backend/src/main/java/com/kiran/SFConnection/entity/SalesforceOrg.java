package com.kiran.SFConnection.entity;

import com.kiran.SFConnection.converter.EncryptedStringConverter;
import com.kiran.SFConnection.enums.OrgType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "salesforce_org")
@Getter
@Setter
@NoArgsConstructor
public class SalesforceOrg {

    @Id
    @GeneratedValue
    private Long id;

    private String orgName;
    private OrgType orgType;
    private String authEndpoint;

    @Convert(converter = EncryptedStringConverter.class)
    private String refreshToken;

    private String instanceUrl;
    private String status;

}
