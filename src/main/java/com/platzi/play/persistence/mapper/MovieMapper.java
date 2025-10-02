package com.platzi.play.persistence.mapper;

import com.platzi.play.domain.dto.MovieDto;
import com.platzi.play.domain.dto.UpdateMovieDto;
import com.platzi.play.persistence.entity.MovieEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * MovieMapper
 *
 * @author user
 * @version 1.0
 */
@Mapper(componentModel = "spring", uses = {GenreMapper.class, StatusMapper.class})
public interface MovieMapper
{
    @Mapping(source = "title", target = "title")
    @Mapping(source = "duration", target = "duration")
    @Mapping(source = "genre", target = "genre", qualifiedByName = "stringToGenre")
    @Mapping(source = "releaseDate", target = "releaseDate" )
    @Mapping(source = "rating", target = "rating")
    @Mapping(source = "status", target = "status", qualifiedByName = "statusToBoolean")
    MovieDto toDto(MovieEntity entity);

    List<MovieDto> toDtos(Iterable<MovieEntity> entities);

    @InheritInverseConfiguration
    @Mapping(source = "genre", target = "genre", qualifiedByName = "genreToString")
    @Mapping(source = "status", target = "status", qualifiedByName = "booleanToStatus")
    MovieEntity toEntity(MovieDto dto);

    void updateEntityFromDto(UpdateMovieDto updateMovieDto, @MappingTarget MovieEntity entity);
}
