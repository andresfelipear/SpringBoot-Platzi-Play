package com.platzi.play.persistence.crud;

import com.platzi.play.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

/**
 * CrudMovieEntity
 *
 * @author user
 * @version 1.0
 */
public interface CrudMovieEntity extends CrudRepository<MovieEntity, Long>
{
    MovieEntity findFirstByTitle(String title);
}
