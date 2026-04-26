package com.example.it210miniproject1.service;

import com.example.it210miniproject1.model.Todo;

import java.util.List;
import java.util.Optional;

public interface ITodoService {
    List<Todo> findAll();
    Optional<Todo> findById(Long id);
    Todo save(Todo todo);
    void deleteById(Long id);
    boolean existsById(Long id);
}