package com.kiran.SFConnection.dto;

import com.kiran.SFConnection.enums.OrgType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrgRegistrationRequestDTO {

    @NotBlank(message = "OrgName is required")
    private String orgName;

    @NotNull(message = "OrgType is required")
    private OrgType orgType;

    @NotBlank(message = "authEndpoint is required")
    private String authEndpoint;

}
