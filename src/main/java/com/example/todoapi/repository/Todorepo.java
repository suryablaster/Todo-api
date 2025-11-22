package com.example.todoapi.repository;

import com.example.todoapi.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Todorepo extends JpaRepository<Todo,Integer> {
}
