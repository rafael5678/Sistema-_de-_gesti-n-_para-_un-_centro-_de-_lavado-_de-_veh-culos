package com.carwash.models.strategy;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PrecioStrategyConverter implements AttributeConverter<PrecioStrategy, String> {

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(PrecioStrategy attribute) {
        try {
            return mapper.writeValueAsString(attribute);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing PrecioStrategy", e);
        }
    }

    @Override
    public PrecioStrategy convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) return null;
        try {
            return mapper.readValue(dbData, PrecioStrategy.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error deserializing PrecioStrategy: " + dbData, e);
        }
    }
}
