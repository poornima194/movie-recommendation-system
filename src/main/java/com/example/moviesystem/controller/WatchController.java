package com.example.moviesystem.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.moviesystem.repository.WatchRepository;
import com.example.moviesystem.entity.WatchHistory;

@RestController
@RequestMapping("/watch")
@CrossOrigin(origins="*")
public class WatchController {

    private final WatchRepository repo;

    public WatchController(WatchRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<WatchHistory> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public WatchHistory add(@RequestBody WatchHistory w) {
        return repo.save(w);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repo.deleteById(id);
    }
}