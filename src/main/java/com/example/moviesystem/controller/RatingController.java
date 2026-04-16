package com.example.moviesystem.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.moviesystem.repository.RatingRepository;
import com.example.moviesystem.repository.WatchRepository;
import com.example.moviesystem.entity.Rating;
import com.example.moviesystem.entity.WatchHistory;

@RestController
@RequestMapping("/ratings")
@CrossOrigin(origins="*")
public class RatingController {

    private final RatingRepository repo;
    private final WatchRepository watchRepo;

    public RatingController(RatingRepository repo, WatchRepository watchRepo) {
        this.repo = repo;
        this.watchRepo = watchRepo;
    }

    @PostMapping
    public Rating add(@RequestBody Rating r) {

        Rating saved = repo.save(r);

        WatchHistory w = new WatchHistory();
        w.setUser_id(r.getUser_id());
        w.setMovie_id(r.getMovie_id());
        w.setWatch_date(new java.sql.Date(System.currentTimeMillis()));

        watchRepo.save(w);

        return saved;
    }
}