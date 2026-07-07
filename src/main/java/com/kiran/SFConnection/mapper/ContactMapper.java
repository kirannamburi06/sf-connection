package com.kiran.SFConnection.mapper;

import com.kiran.SFConnection.dto.ContactResponseDTO;
import com.sforce.soap.partner.sobject.SObject;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper {

    public ContactResponseDTO toDTO(SObject sObject) {

        String id = (String) sObject.getField("Id");
        String firstName = (String) sObject.getField("FirstName");
        String lastName = (String) sObject.getField("LastName");

        ContactResponseDTO responseDTO = new ContactResponseDTO();

        responseDTO.setId(id);
        responseDTO.setFirstName(firstName);
        responseDTO.setLastName(lastName);

        return responseDTO;
    }

}
