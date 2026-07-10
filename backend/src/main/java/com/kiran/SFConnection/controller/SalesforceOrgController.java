package com.kiran.SFConnection.controller;

import com.kiran.SFConnection.dto.AuthorizationURLResponseDTO;
import com.kiran.SFConnection.dto.ContactResponseDTO;
import com.kiran.SFConnection.dto.OrgRegistrationRequestDTO;
import com.kiran.SFConnection.dto.OrgResponseDTO;
import com.kiran.SFConnection.enums.OrgType;
import com.kiran.SFConnection.service.SalesforceMetadataService;
import com.kiran.SFConnection.service.SalesforceOrgInitService;
import com.kiran.SFConnection.service.SalesforceOrgService;
import com.kiran.SFConnection.service.SalesforcePartnerService;
import com.sforce.soap.metadata.DescribeMetadataObject;
import com.sforce.soap.metadata.DescribeMetadataResult;
import com.sforce.ws.ConnectionException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/orgs")
@RequiredArgsConstructor
public class SalesforceOrgController {

    private final SalesforceOrgInitService orgInitService;
    private final SalesforceMetadataService metadataService;
    private final SalesforcePartnerService partnerService;
    private final SalesforceOrgService orgService;

    @GetMapping
    public ResponseEntity<List<OrgResponseDTO>> getAllOrgs() {

        List<OrgResponseDTO> response = orgService.getAllOrgs();

        return ResponseEntity.status(200).body(response);

    }

    @PostMapping("/init")
    public ResponseEntity<AuthorizationURLResponseDTO> initRegistration(
            @Valid @RequestBody OrgRegistrationRequestDTO dto
    ) {
        String authorizeUrl = orgInitService.initiateRegistration(dto);

        return ResponseEntity.status(200).body(
                new AuthorizationURLResponseDTO(authorizeUrl)
        );
    }

    /*@GetMapping("/init")
    public ResponseEntity<Void> initRegistration(
             @RequestParam String orgName,
             @RequestParam OrgType orgType,
             @RequestParam String authEndpoint,
             @RequestParam String consumerKey,
             @RequestParam String consumerSecret
    ) {

        OrgRegistrationRequestDTO dto = new OrgRegistrationRequestDTO();
        dto.setOrgName(orgName);
        dto.setOrgType(orgType);
        dto.setAuthEndpoint(authEndpoint);
        dto.setConsumerKey(consumerKey);
        dto.setConsumerSecret(consumerSecret);

        String authorizeUrl = orgInitService.initiateRegistration(dto);

        return ResponseEntity.status(302)
                .header(HttpHeaders.LOCATION, authorizeUrl)
                .build();

    }*/

    @DeleteMapping("/{orgName}")
    public ResponseEntity<Void> unregisterOrg(@PathVariable String orgName) {

        orgService.unregisterOrg(orgName);

        return ResponseEntity.status(204).build();

    }

    @GetMapping("/metadata/describe")
    public ResponseEntity<List<String>> describeMetadata(
            @RequestParam String orgName,
            @RequestParam String apiVersion
    ) throws ConnectionException {

        DescribeMetadataResult metadataResult = metadataService.describeMetadata(orgName, apiVersion);

        List<String> response = Arrays.stream(metadataResult.getMetadataObjects())
                .map(DescribeMetadataObject::getXmlName)
                .toList();

        return ResponseEntity.status(200).body(response);

    }

    @GetMapping("/objects/contact")
    public ResponseEntity<List<ContactResponseDTO>> getContacts(@RequestParam String orgName) throws ConnectionException {

        return ResponseEntity.status(200).body(
                partnerService.getContacts(orgName)
        );

    }
}