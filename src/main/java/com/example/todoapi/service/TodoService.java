package com.example.todoapi.service;

import com.example.todoapi.model.Todo;
import com.example.todoapi.repository.Todorepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private Todorepo todorepo;

    public TodoService(Todorepo todorepo) {
        this.todorepo = todorepo;
    }

    public Todo addtodo(Todo todo){
        Todo newtodo = new Todo();
        newtodo.setTitle(todo.getTitle());
        newtodo.setContent(todo.getContent());

        todorepo.save(newtodo);

        return newtodo;
    }

    public List<Todo> alltods (){
        return todorepo.findAll();
    }
}
