
package org.utsav.web.popcorn.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.utsav.web.popcorn.enums.Genre;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Converter
public class GenreSetConverter implements AttributeConverter<Set<Genre>, String> {

    @Override
    public String convertToDatabaseColumn(Set<Genre> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return "";
        }
        return attribute.stream()
                .map(Enum::name)
                .collect(Collectors.joining(","));
    }

    @Override
    public Set<Genre> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return new HashSet<>();
        }
        return Arrays.stream(dbData.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Genre::valueOf)
                .collect(Collectors.toSet());
    }
}