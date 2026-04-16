package com.example.moviesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviesystem.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {}