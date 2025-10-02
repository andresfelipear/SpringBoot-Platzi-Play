package com.platzi.play.domain.exception;

/**
 * MovieAlreadyExistsException
 *
 * @author user
 * @version 1.0
 */
public class MovieAlreadyExistsException extends RuntimeException
{
    public MovieAlreadyExistsException(String movieTitle){
        super("The movie " + movieTitle + " already exists");
    }
}
