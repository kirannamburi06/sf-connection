package com.kiran.SFConnection.dto;

import com.kiran.SFConnection.enums.OrgType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrgRegistrationRequestDTO {

    private String orgName;
    private OrgType orgType;
    private String authEndpoint;
    private String consumerKey;
    private String consumerSecret;

}
