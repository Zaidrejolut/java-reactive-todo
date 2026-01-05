package com.example.reactive.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("todos")
public class Todo {

    @Id
    private Long id;
    private String title;
    private Boolean completed;
}
