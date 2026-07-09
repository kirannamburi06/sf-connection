package com.kiran.SFConnection.dto;

import com.kiran.SFConnection.enums.OrgType;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrgResponseDTO {

    private Long id;
    private String orgName;
    private OrgType orgType;
    private String authEndpoint;
    private String instanceUrl;
    private String status;

}
