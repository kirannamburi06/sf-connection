package com.kiran.SFConnection.controller;

import com.kiran.SFConnection.dto.ContactResponseDTO;
import com.kiran.SFConnection.service.SalesforceService;
import com.sforce.soap.partner.sobject.SObject;
import com.sforce.ws.ConnectionException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/salesforce")
@RequiredArgsConstructor
public class SalesforceController {

    private final SalesforceService salesforceService;

    @GetMapping("/contacts")
    public ResponseEntity<List<ContactResponseDTO>> getContacts() throws ConnectionException {

        List<ContactResponseDTO> result = salesforceService.getContacts();

        return ResponseEntity.status(200).body(
                result
        );

    }

}
