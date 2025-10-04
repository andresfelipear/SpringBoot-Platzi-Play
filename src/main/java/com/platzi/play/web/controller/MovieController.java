package com.platzi.play.web.controller;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.SuggestRequestDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.service.MovieService;
import com.platzi.play.domain.service.PlatziPlayAiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * MovieController
 *
 * @author user
 * @version 1.0
 */
@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies of PlatziPlay")
public class MovieController
{
    private final MovieService movieService;
    private final PlatziPlayAiService aiService;

    public MovieController(final MovieService movieService,
                           final PlatziPlayAiService aiService)
    {
        this.movieService = movieService;
        this.aiService = aiService;
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> getAll()
    {
        return ResponseEntity.ok(this.movieService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a movie by id",
            description = "Returns the movie that match the given id.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Movie was found."),
                    @ApiResponse(responseCode = "404", description = "Movie was not found.", content = @Content)
            }
    )
    public ResponseEntity<MovieDto> getById(@Parameter(description = "Movie identifier", example = "9") @PathVariable final Long id)
    {
        MovieDto movieDto = this.movieService.getById(id);
        if(movieDto == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movieDto);
    }

    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody
                                                           SuggestRequestDto suggestRequestDto)
    {
        return ResponseEntity.ok(this.aiService.generateMoviesSuggestion(suggestRequestDto.userPreferences()));
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(@RequestBody @Valid final MovieDto movieDto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.movieService.addNew(movieDto));

    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable final long id,
                                                @RequestBody @Valid final UpdateMovieDto updateMovieDto)
    {
        return ResponseEntity.ok(this.movieService.update(id,
                                                          updateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable final long id)
    {
        this.movieService.delete(id);
        return ResponseEntity.ok().build();
    }
}
