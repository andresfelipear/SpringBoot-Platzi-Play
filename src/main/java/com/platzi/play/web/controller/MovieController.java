package com.platzi.play.web.controller;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.service.MovieService;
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
public class MovieController
{
    private final MovieService movieService;

    public MovieController(final MovieService movieService)
    {
        this.movieService = movieService;
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> getAll()
    {
        return ResponseEntity.ok(this.movieService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getById(@PathVariable final Long id)
    {
        MovieDto movieDto = this.movieService.getById(id);
        if(movieDto == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movieDto);
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(@RequestBody final MovieDto movieDto){
        return  ResponseEntity.status(HttpStatus.CREATED).body(this.movieService.addNew(movieDto));

    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable final long id, @RequestBody final UpdateMovieDto updateMovieDto)
    {
        return ResponseEntity.ok(this.movieService.update(id, updateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MovieDto> deleteMovie(@PathVariable final long id){
        MovieDto movieDto = this.movieService.getById(id);
        if(movieDto == null){
            return ResponseEntity.notFound().build();
        }
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
