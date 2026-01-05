package com.example.reactive.Mappers;

import com.example.reactive.Dtos.TodoDto;
import com.example.reactive.Entity.Todo;

public class TodoMapper {
    public  static TodoDto toDto(Todo todo){
        return new TodoDto(
                todo.getId(),
                todo.getTitle(),
                todo.getCompleted()

        );
    }


    public  static Todo toEntity(TodoDto todo){
        return new Todo(
                todo.getId(),
                todo.getTitle(),
                todo.getCompleted()
        );
    }
}
