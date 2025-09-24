package com.platzi.play.persistence.mapper;

import com.platzi.play.domain.Genre;
import org.mapstruct.Named;

/**
 * GenreMapper
 *
 * @author user
 * @version 1.0
 */
public class GenreMapper
{
    @Named("stringToGenre")
    public static Genre stringToGenre(String genre){
        if(genre == null){
            return null;
        }

        return switch(genre.toUpperCase()){
            case "ACTION" -> Genre.ACTION;
            case "COMEDY" -> Genre.COMEDY;
            case "DRAMA" -> Genre.DRAMA;
            case "ANIMATION" -> Genre.ANIMATION;
            case "HORROR" -> Genre.HORROR;
            case "SCIENCE_FICTION" -> Genre.SCIENCE_FICTION;
            default -> null;
        };
    }

    @Named("genreToString")
    public static String genreToString(Genre genre)
    {
        if(genre == null){
            return null;
        }
        return genre.toString();
    }
}
