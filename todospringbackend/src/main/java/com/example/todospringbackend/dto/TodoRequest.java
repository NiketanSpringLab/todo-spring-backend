package com.example.todospringbackend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TodoRequest {
    private String title;
    private String description;
    private LocalDate date;
}
