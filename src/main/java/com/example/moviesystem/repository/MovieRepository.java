package com.example.moviesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviesystem.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {}