package com.example.reactive.Repository;

import com.example.reactive.Entity.Todo;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TodoRepository extends ReactiveCrudRepository<Todo,Long> {
}
