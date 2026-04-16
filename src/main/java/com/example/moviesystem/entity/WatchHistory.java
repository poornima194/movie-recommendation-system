package com.example.moviesystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Watch_History")
public class WatchHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int user_id;
    private int movie_id;

    private java.sql.Date watch_date;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUser_id() { return user_id; }
    public void setUser_id(int user_id) { this.user_id = user_id; }

    public int getMovie_id() { return movie_id; }
    public void setMovie_id(int movie_id) { this.movie_id = movie_id; }

    public java.sql.Date getWatch_date() { return watch_date; }
    public void setWatch_date(java.sql.Date watch_date) { this.watch_date = watch_date; }
}