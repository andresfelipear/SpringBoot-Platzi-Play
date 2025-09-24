package com.platzi.play.domain.service;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.repository.MovieRepository;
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

    public List<MovieDto> getAll(){
        return this.movieRepository.getAll();
    }
}
