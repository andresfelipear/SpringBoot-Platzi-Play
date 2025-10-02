package com.platzi.play.domain.exception;

/**
 * MovieNotExistsException
 *
 * @author user
 * @version 1.0
 */
public class MovieNotExistsException extends RuntimeException
{
    public MovieNotExistsException(final Long id){
        super("The movie with id " + id + " does not exist");
    }
}
