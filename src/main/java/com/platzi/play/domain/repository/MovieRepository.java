package com.platzi.play.domain.repository;

import com.platzi.play.domain.dto.MovieDto;

import java.util.List;

/**
 * MovieRepository
 *
 * @author user
 * @version 1.0
 */
public interface MovieRepository
{
    List<MovieDto> getAll();
}
