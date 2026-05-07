package com.abizar.bankingsystem.utils;

import com.abizar.bankingsystem.enums.AccountStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StatusConverter implements AttributeConverter<AccountStatus, String> {
    @Override
    public String convertToDatabaseColumn(AccountStatus attribute) {
        if (attribute == null) return null;
        return attribute.name();
    }

    @Override
    public AccountStatus convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return AccountStatus.valueOf(dbData);
    }
}
