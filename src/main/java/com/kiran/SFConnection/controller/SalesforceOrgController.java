package com.kiran.SFConnection.controller;

import com.kiran.SFConnection.dto.OrgRegistrationRequestDTO;
import com.kiran.SFConnection.enums.OrgType;
import com.kiran.SFConnection.service.SalesforceOrgInitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orgs")
@RequiredArgsConstructor
public class SalesforceOrgController {

    private final SalesforceOrgInitService orgInitService;

    /*@PostMapping("/init")
    public ResponseEntity<Void> initRegistration(@RequestBody OrgRegistrationRequestDTO dto) {
        String authorizeUrl = orgInitService.initiateRegistration(dto);

        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, authorizeUrl)
                .build();
    }*/

    @GetMapping("/init")
    public ResponseEntity<Void> initRegistration(@RequestParam String orgName,
                                                 @RequestParam OrgType orgType,
                                                 @RequestParam String authEndpoint,
                                                 @RequestParam String consumerKey,
                                                 @RequestParam String consumerSecret) {
        OrgRegistrationRequestDTO dto = new OrgRegistrationRequestDTO();
        dto.setOrgName(orgName);
        dto.setOrgType(orgType);
        dto.setAuthEndpoint(authEndpoint);
        dto.setConsumerKey(consumerKey);
        dto.setConsumerSecret(consumerSecret);

        String authorizeUrl = orgInitService.initiateRegistration(dto);

        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, authorizeUrl)
                .build();
    }
}