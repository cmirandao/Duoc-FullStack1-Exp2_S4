package com.duoc.movies.services;

import com.duoc.movies.models.MovieModel;

import java.util.List;
import java.util.Optional;

public interface MoviesService {
    List<MovieModel> getAll();
    Optional<MovieModel> getMovieById(Long id);
}
