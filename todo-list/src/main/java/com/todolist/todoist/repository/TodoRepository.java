package com.todolist.todoist.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.todolist.todoist.model.Todo;

public interface TodoRepository extends MongoRepository<Todo, String> {
    
}
