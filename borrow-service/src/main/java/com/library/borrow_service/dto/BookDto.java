package com.library.borrow_service.dto;

import lombok.Data;

@Data
public class BookDto {
    private Long id;
    private String title;
    private String author;
    private Integer availableCopies;
    private Boolean available;

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    public boolean getAvailable() {
        return available;
    }
}