package com.duoc.movies.models;

import java.time.Year;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="movie")
public class MovieModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "title")
    private String title;

    @Column (name = "year_movie")
    private Year year_movie;

    @Column (name = "director")
    private String director;

    @Column (name = "genre")
    private String genre;

    @Column (name = "synopsis")
    private String synopsis;

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Year getYear() {
        return year_movie;
    }
    public String getDirector() {
        return director;
    }
    public String getGenre() {
        return genre;
    }
    public String getSynopsis() {
        return synopsis;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setYear(Year year_movie) {
        this.year_movie = year_movie;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
}
