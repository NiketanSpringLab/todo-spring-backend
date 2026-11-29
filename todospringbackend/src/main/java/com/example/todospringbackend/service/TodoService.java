package com.example.todospringbackend.service;

import com.example.todospringbackend.model.Todo;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
    private final Map<Long, Todo> todos=new ConcurrentHashMap<>();
    private final AtomicLong idGenerator=new AtomicLong(1);

    public List<Todo> getAllTodo(){
        return new ArrayList<>(todos.values());
    }

    public Todo getTodoById(Long id){
        Todo todo=todos.get(id);

        if(todo==null){
            throw new RuntimeException("Todo not found");
        }

        return todo;
    }

    public Todo createTodo(
            String title,
            String description,
            String date,
            MultipartFile image
    )throws IOException {
        Todo todo=new Todo();
        todo.setId(idGenerator.getAndIncrement());
        todo.setTitle(title);
        todo.setDescription(description);

        if(date !=null && !date.isBlank()){
            todo.setDate(java.time.LocalDate.parse(date));
        }

        if(image !=null && !image.isEmpty()){
            todo.setImage(image.getBytes());
            todo.setImageContentType(image.getContentType());
        }
        todos.put(todo.getId(),todo);
        return todo;
    }

    public Todo updateTodo(
            Long id,
            String title,
            String description,
            String date,
            MultipartFile image
    ) throws IOException {
        Todo todo=getTodoById(id);

        todo.setTitle(title);
        todo.setDescription(description);

        if(date !=null && date.isBlank()){
            todo.setDate(java.time.LocalDate.parse(date));
        }

        if(image !=null && !image.isEmpty()){
            todo.setImage(image.getBytes());
            todo.setImageContentType(image.getContentType());
        }
        return todo;
    }

    public void deleteTodo(Long id){
        Todo removedTodo=todos.remove(id);

        if(removedTodo==null){
            throw new RuntimeException("Todo not found");
        }
    }


}
