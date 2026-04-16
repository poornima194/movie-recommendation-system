package com.example.moviesystem.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.moviesystem.repository.UserRepository;
import com.example.moviesystem.entity.User;

@RestController
@CrossOrigin
@RequestMapping("/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<User> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public User add(@RequestBody User u) {
        return repo.save(u);
    }
    @PutMapping("/{id}")
    public User update(@PathVariable("id") int id, @RequestBody User u) {
        u.setUser_id(id);
        return repo.save(u);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") int id) {
        repo.deleteById(id);
    }
    
}