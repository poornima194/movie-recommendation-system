package com.example.moviesystem.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.*;

@RestController
@RequestMapping("/reports")
@CrossOrigin
public class ReportController {

    private final JdbcTemplate jdbc;

    public ReportController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // ⭐ Top Rated Movies
    @GetMapping("/top")
    public List<Map<String,Object>> topMovies() {
        return jdbc.queryForList(
            "SELECT m.title, AVG(r.rating) avg_rating " +
            "FROM Movies m JOIN Ratings r ON m.movie_id=r.movie_id " +
            "GROUP BY m.movie_id ORDER BY avg_rating DESC"
        );
    }

    // 🎭 Popular Genres
    @GetMapping("/genres")
    public List<Map<String,Object>> popularGenres() {
        return jdbc.queryForList(
            "SELECT m.genre, COUNT(*) total_views " +
            "FROM Movies m JOIN Watch_History w ON m.movie_id=w.movie_id " +
            "GROUP BY m.genre ORDER BY total_views DESC"
        );
    }

    // 🔥 Trending Movies
    @GetMapping("/trending")
    public List<Map<String,Object>> trending() {
        return jdbc.queryForList(
            "SELECT m.title, COUNT(*) views " +
            "FROM Movies m JOIN Watch_History w ON m.movie_id=w.movie_id " +
            "WHERE w.watch_date >= CURDATE() - INTERVAL 7 DAY " +
            "GROUP BY m.movie_id ORDER BY views DESC"
        );
    }

    // 🤝 Recommendation
    @GetMapping("/recommend/{id}")
    public List<Map<String,Object>> recommend(@PathVariable("id") int id) {
        return jdbc.queryForList(
            "SELECT r2.movie_id, COUNT(*) score " +
            "FROM Ratings r1 JOIN Ratings r2 ON r1.user_id=r2.user_id " +
            "WHERE r1.movie_id=? AND r1.movie_id!=r2.movie_id " +
            "GROUP BY r2.movie_id ORDER BY score DESC",
            id
        );
    }

    // 📊 User Behavior
    @GetMapping("/users")
    public List<Map<String,Object>> userStats() {
        return jdbc.queryForList(
            "SELECT u.name, COUNT(w.movie_id) total_watched " +
            "FROM Users u LEFT JOIN Watch_History w " +
            "ON u.user_id=w.user_id GROUP BY u.user_id"
        );
    }
}