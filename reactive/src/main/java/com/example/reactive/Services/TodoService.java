package com.example.reactive.Services;

import com.example.reactive.Dtos.TodoDto;
import com.example.reactive.Entity.Todo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface TodoService {
     Flux<TodoDto> findAll();
    Mono<TodoDto> findById(Long id);
    Mono<TodoDto> updateById(Long id, TodoDto dto);
    Mono<TodoDto> save(TodoDto todo);
    Mono<Void> delete(Long id);
}
