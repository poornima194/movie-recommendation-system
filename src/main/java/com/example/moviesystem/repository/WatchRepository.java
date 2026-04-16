package com.example.moviesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviesystem.entity.WatchHistory;

public interface WatchRepository extends JpaRepository<WatchHistory, Integer> {}