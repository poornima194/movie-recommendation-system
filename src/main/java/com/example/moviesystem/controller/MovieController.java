package com.example.moviesystem.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.moviesystem.repository.MovieRepository;
import com.example.moviesystem.entity.Movie;

@RestController
@CrossOrigin
@RequestMapping("/movies")
public class MovieController {

    private final MovieRepository repo;

    public MovieController(MovieRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Movie> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Movie add(@RequestBody Movie m) {
        return repo.save(m);
    }
    @PutMapping("/{id}")
    public Movie update(@PathVariable("id") int id, @RequestBody Movie m) {
        m.setMovie_id(id);
        return repo.save(m);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") int id) {
        repo.deleteById(id);
    }
}