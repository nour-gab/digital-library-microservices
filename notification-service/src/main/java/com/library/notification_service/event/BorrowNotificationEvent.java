package com.library.notification_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowNotificationEvent {
    private String username;
    private String bookTitle;
    private Long borrowId;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private String message;

    public String getUsername() {
        return username;
    }
    public String getBookTitle() {
        return bookTitle;
    }
    public Long getBorrowId() {
        return borrowId;
    }
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    public String getMessage() {
        return message;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setBorrowId(Long borrowId) {
        this.borrowId = borrowId;
    }
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }
    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}