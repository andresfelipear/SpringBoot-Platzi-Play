package com.platzi.play.persistence.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * MovieEntity
 *
 * @author Andres Arevalo
 * @version 1.0
 */
@Entity
@Table(name = "platzi_play_movies")
public class MovieEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150, unique = true)
    private String title;

    @Column(nullable = false, precision = 3)
    private Integer duration;
    
    @Column(nullable = false, length = 40)
    private String genre;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(precision = 3, scale = 2)
    private BigDecimal rating;

    @Column(length = 1)
    private String status;


    public String getTitle()
    {
        return title;
    }

    public void setTitle(final String title)
    {
        this.title = title;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(final Integer duration)
    {
        this.duration = duration;
    }

    public String getGenre()
    {
        return genre;
    }

    public void setGenre(final String genre)
    {
        this.genre = genre;
    }

    public LocalDate getReleaseDate()
    {
        return releaseDate;
    }

    public void setReleaseDate(final LocalDate releaseDate)
    {
        this.releaseDate = releaseDate;
    }

    public BigDecimal getRating()
    {
        return rating;
    }

    public void setRating(final BigDecimal rate)
    {
        this.rating = rate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(final String state)
    {
        this.status = state;
    }

    public void setId(final Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
}


