package com.kiran.SFConnection.mapper;

import com.kiran.SFConnection.dto.OrgResponseDTO;
import com.kiran.SFConnection.entity.SalesforceOrg;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@NoArgsConstructor
@Component
public class OrgMapper {

    public OrgResponseDTO toDTO(SalesforceOrg org) {

        OrgResponseDTO responseDTO = new OrgResponseDTO();

        responseDTO.setId(org.getId());
        responseDTO.setOrgName(org.getOrgName());
        responseDTO.setOrgType(org.getOrgType());
        responseDTO.setStatus(org.getStatus());
        responseDTO.setAuthEndpoint(org.getAuthEndpoint());
        responseDTO.setInstanceUrl(org.getInstanceUrl());

        return responseDTO;
    }

}
