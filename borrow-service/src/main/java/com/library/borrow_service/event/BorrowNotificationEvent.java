package com.library.borrow_service.event;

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
}