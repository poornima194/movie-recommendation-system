package com.example.moviesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviesystem.entity.Rating;

public interface RatingRepository extends JpaRepository<Rating, Integer> {}