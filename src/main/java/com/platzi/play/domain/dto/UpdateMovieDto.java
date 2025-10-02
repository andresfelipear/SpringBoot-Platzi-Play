package com.platzi.play.domain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record UpdateMovieDto(
        @NotBlank(message = "title is mandatory")
        String title,
        @PastOrPresent(message = "release date should be previous or the current date")
        LocalDate releaseDate,
        @Min(value = 0, message = "Can't be lower than 0")
        @Max(value = 5, message = "Can't be greater than 5")
        Double rating
)
{
}
