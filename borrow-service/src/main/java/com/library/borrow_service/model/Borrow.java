package com.library.borrow_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.Map;

@Table("borrows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrow {

    @Id
    private Long id;

    private Long bookId;

    private String username;  // Who borrowed

    private LocalDateTime borrowDate;

    private LocalDateTime dueDate;  // When to return

    private LocalDateTime returnDate;  // Actual return date (null if not returned)

    private String status;  // "ACTIVE", "RETURNED", "OVERDUE"

    public void setBookId(@Nullable Object bookId) {
        if (bookId instanceof Long) {
            this.bookId = (Long) bookId;
        } else {
            this.bookId = null;
        }
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public long getBookId() {
        return bookId;
    }

    public long getId() {
        return id;
    }
}