package com.example.it210miniproject1.repository;

import com.example.it210miniproject1.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}