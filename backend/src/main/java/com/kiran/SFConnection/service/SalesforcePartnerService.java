package com.kiran.SFConnection.service;

import com.kiran.SFConnection.dto.ContactResponseDTO;
import com.kiran.SFConnection.mapper.ContactMapper;
import com.sforce.soap.partner.PartnerConnection;
import com.sforce.soap.partner.QueryResult;
import com.sforce.soap.partner.sobject.SObject;
import com.sforce.ws.ConnectionException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalesforcePartnerService {

    private final SalesforceConnectionFactory connectionFactory;
    private final ContactMapper contactMapper;

    public List<ContactResponseDTO> getContacts(String orgName) throws ConnectionException {

        PartnerConnection partnerConnection = connectionFactory.getPartnerConnection(orgName);

        QueryResult queryResult = partnerConnection.query("select id, firstname, lastname from contact");

        List<ContactResponseDTO> result = new ArrayList<>();

        for (SObject sObject : queryResult.getRecords()) {

            result.add(contactMapper.toDTO(sObject));

        }

        return result;

    }

}
