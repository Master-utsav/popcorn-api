package org.utsav.web.popcorn.dto;

import org.utsav.web.popcorn.enums.Genre;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Set;

public record MovieDTO(
        Integer id,
        String movieName,
        String title,
        String description,
        Set<Genre> genre,
        String imageUrl,
        LocalDate releasedDate,
        BigDecimal rating,
        Integer createdBy,
        LocalDateTime createdAt
) {
    public MovieDTO() {
        this(
                null,
                null,
                null,
                null,
                Collections.emptySet(),
                null,
                null,
                null,
                null,
                null
        );
    }
}