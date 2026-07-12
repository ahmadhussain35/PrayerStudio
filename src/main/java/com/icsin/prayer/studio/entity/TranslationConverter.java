package com.icsin.prayer.studio.entity;

import jakarta.persistence.AttributeConverter;

import java.util.List;

public class TranslationConverter implements AttributeConverter<List<TranslationData>, String> {
    @Override
    public String convertToDatabaseColumn(List<TranslationData> attribute) {
        return "";
    }

    @Override
    public List<TranslationData> convertToEntityAttribute(String dbData) {
        return List.of();
    }
}
