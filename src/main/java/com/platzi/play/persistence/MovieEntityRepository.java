package com.platzi.play.persistence;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.repository.MovieRepository;
import com.platzi.play.persistence.crud.CrudMovieEntity;
import com.platzi.play.persistence.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * MovieEntityRepository
 *
 * @author user
 * @version 1.0
 */
@Repository
public class MovieEntityRepository implements MovieRepository
{
    private final CrudMovieEntity crudMovieEntity;
    private final MovieMapper movieMapper;

    public MovieEntityRepository(final CrudMovieEntity crudMovieEntity,
                                 final MovieMapper movieMapper)
    {
        this.crudMovieEntity = crudMovieEntity;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDto> getAll()
    {
        return this.movieMapper.toDtos(this.crudMovieEntity.findAll());
    }
}
