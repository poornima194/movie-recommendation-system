package com.example.moviesystem.entity;

import java.io.Serializable;
import java.util.Objects;

public class RatingId implements Serializable {

    private int user_id;
    private int movie_id;

    public RatingId() {}

    public RatingId(int user_id, int movie_id) {
        this.user_id = user_id;
        this.movie_id = movie_id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RatingId)) return false;
        RatingId that = (RatingId) o;
        return user_id == that.user_id && movie_id == that.movie_id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(user_id, movie_id);
    }
}