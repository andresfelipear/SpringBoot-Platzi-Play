package com.platzi.play.domain.service;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.domain.repository.MovieRepository;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * MovieService
 *
 * @author user
 * @version 1.0
 */
@Service
public class MovieService
{
    private final MovieRepository movieRepository;


    public MovieService(final MovieRepository movieRepository)
    {
        this.movieRepository = movieRepository;
    }

    @Tool("Search for all the movies in the platform.")
    public List<MovieDto> getAll()
    {
        return this.movieRepository.getAll();
    }

    public MovieDto getById(final Long id)
    {
        return this.movieRepository.getById(id);
    }

    public MovieDto addNew(final MovieDto movieDto)
    {
        return this.movieRepository.save(movieDto);
    }

    public MovieDto update(final Long id,
                           final UpdateMovieDto updateMovieDto)
    {
        return this.movieRepository.update(id, updateMovieDto);
    }

    public void delete(final Long id){
        this.movieRepository.delete(id);
    }

}
