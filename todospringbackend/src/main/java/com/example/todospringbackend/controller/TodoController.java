package com.example.todospringbackend.controller;

import com.example.todospringbackend.model.Todo;
import com.example.todospringbackend.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@CrossOrigin
public class TodoController {
    private final TodoService todoService;
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos(){
        return ResponseEntity.ok(
                todoService.getAllTodo()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id){
        return ResponseEntity.ok(
                todoService.getTodoById(id)
        );
    }
    @PostMapping(consumes= MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Todo> createTodo(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String date,
            @RequestParam(required=false) MultipartFile image
    )throws IOException {
        Todo todo=todoService.createTodo(title,description,date,image);
        return ResponseEntity.ok(todo);

    }
    @PutMapping(
            value = "/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Todo> updateTodo(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String date,
            @RequestParam(required = false) MultipartFile image
    ) throws IOException{
        Todo todo=todoService.updateTodo(id,title,description,date,image);
        return ResponseEntity.ok(todo);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id){
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
