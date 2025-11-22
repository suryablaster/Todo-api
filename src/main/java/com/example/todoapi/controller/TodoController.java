package com.example.todoapi.controller;

import com.example.todoapi.model.Todo;
import com.example.todoapi.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {
    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/hello")
    public ResponseEntity<String > sayhello(){
        return new ResponseEntity<>("success", HttpStatus.ACCEPTED);

    }
    @PostMapping("/todos")
    public String addtodo(@RequestBody Todo todo){
        todoService.addtodo(todo);
        return "added successfully";
    }
    @GetMapping("/todos")
    private List<Todo> alltodos(){
        return todoService.alltods();
    }
}
