package com.duoc.movies.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.movies.models.MovieModel;
import com.duoc.movies.repositories.MovieRepo;

@Service
public class MoviesServiceImpl implements MoviesService {
    @Autowired
    private MovieRepo repository;

    @Override
    public List<MovieModel> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<MovieModel> getMovieById(Long id) {
        return repository.findById(id);
    }

}
