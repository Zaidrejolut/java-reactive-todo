package com.example.reactive.Controllers;


import com.example.reactive.Dtos.TodoDto;
import com.example.reactive.Services.TodoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@RestController
@RequestMapping("/todos")
public class TodoController {
    private  final TodoService todoService;

    @GetMapping
    public Flux<TodoDto> getAllTodos(){
        return todoService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<TodoDto> getTodoById(@PathVariable Long id){
        return todoService.findById(id);
    }

    @PostMapping
    public Mono<TodoDto> createTodo(@RequestBody TodoDto dto){
        return todoService.save(dto);
    }

    @PutMapping("/{id}")
    public Mono<TodoDto> updateTodo(@PathVariable Long id,@RequestBody TodoDto dto){
        return todoService.updateById(id,dto);
    }

    @DeleteMapping("/{id}")
    public Mono<String> deleteTodo(@PathVariable Long id){
        return todoService.delete(id).then(Mono.just("Todo deleted successfully"));
    }
}
