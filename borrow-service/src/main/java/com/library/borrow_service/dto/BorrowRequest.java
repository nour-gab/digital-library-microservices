package com.library.borrow_service.dto;

import lombok.Data;
import org.jspecify.annotations.Nullable;

@Data
public class BorrowRequest {
    private Long bookId;
    private String username;

    public @Nullable Long getBookId() {
        return bookId;
    }
    public @Nullable String getUsername() {
        return username;
    }
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
    public void setUsername(String username) {
        this.username = username;
    }
}