package com.todolist.todoist.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

@Document("todos")
public class Todo {
    @Id
    private String todoId;
    private String description;
    private boolean isCompleted;
}
