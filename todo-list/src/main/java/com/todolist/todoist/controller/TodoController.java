package com.todolist.todoist.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todolist.todoist.model.Todo;
import com.todolist.todoist.service.TodoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
@CrossOrigin
@RestController
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }
    
    @GetMapping("/todos")
    public List<Todo> getTodos() {
        return service.getTodos();
    }

    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping("/todos")
    public Todo addTodo(@RequestBody Todo todo) {
        return service.addTodo(todo);
    }
    
}
