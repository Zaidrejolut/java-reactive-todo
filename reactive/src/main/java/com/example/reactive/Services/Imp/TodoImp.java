package com.example.reactive.Services.Imp;

import com.example.reactive.Dtos.TodoDto;
import com.example.reactive.Entity.Todo;
import com.example.reactive.Mappers.TodoMapper;
import com.example.reactive.Repository.TodoRepository;
import com.example.reactive.Services.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
@AllArgsConstructor
public class TodoImp implements TodoService {
    private final TodoRepository todoRepository;

    @Override
    public Flux<TodoDto> findAll(){
        return todoRepository.findAll().map(TodoMapper::toDto);
    }


    @Override
    public Mono<TodoDto> findById(Long id){
        return todoRepository.findById(id).map(TodoMapper::toDto);
    }

    @Override
    public Mono<TodoDto> save(TodoDto todo){
        Todo entity = TodoMapper.toEntity(todo);

        return todoRepository.save(entity).map(TodoMapper::toDto);
    }

    @Override
    public Mono<TodoDto> updateById(Long id, TodoDto dto){
        return todoRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Todo not found")))
                .flatMap(existingTodo -> {
                    existingTodo.setTitle(dto.getTitle());
                    existingTodo.setCompleted(dto.getCompleted());

                    return  todoRepository.save(existingTodo);
                }).map(TodoMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id){
        return todoRepository.deleteById(id);
    }


}
