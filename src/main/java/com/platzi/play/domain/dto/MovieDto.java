package com.platzi.play.domain.dto;

import com.platzi.play.domain.Genre;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record MovieDto(
        Long id,
        @NotBlank(message = "title is mandatory")
        String title,
        @NotNull(message = "duration is mandatory")
        @Min(value = 0, message = "duration can't be lower than 0")
        Integer duration,
        Genre genre,
        @PastOrPresent(message = "release date should be previous or the current date")
        LocalDate releaseDate,
        Double rating,
        Boolean status
)
{
}
