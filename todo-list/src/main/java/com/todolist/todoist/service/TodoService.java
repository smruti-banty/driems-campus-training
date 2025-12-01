package com.todolist.todoist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.todolist.todoist.model.Todo;
import com.todolist.todoist.repository.TodoRepository;

@Service
public class TodoService {
    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> getTodos() {
        return repository.findAll();
    }

    public Todo addTodo(Todo todo) {
        return repository.save(todo);
    }
    
}