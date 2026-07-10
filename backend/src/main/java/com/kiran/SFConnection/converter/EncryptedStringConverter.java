package com.kiran.SFConnection.converter;

import com.kiran.SFConnection.service.EncryptionService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;

@Converter
@RequiredArgsConstructor
public class EncryptedStringConverter implements AttributeConverter<String, String> {

    private final EncryptionService encryptionService;

    @Override
    public String convertToDatabaseColumn(String s) {
        return encryptionService.encrypt(s);
    }

    @Override
    public String convertToEntityAttribute(String s) {
        return encryptionService.decrypt(s);
    }
}
