package com.duoc.movies.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.duoc.movies.models.MovieModel;
import com.duoc.movies.services.MoviesService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
@CrossOrigin(origins = "*")
public class MoviesController {
        @Autowired
        private MoviesService service;

        @GetMapping
        public List<MovieModel> getAll() {
                return service.getAll();
        }

        @GetMapping("/{id}")
        public Optional<MovieModel> getMovieById(@PathVariable Long id) {
                return service.getMovieById(id);
        }

}
