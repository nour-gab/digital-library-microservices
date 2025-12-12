package com.library.notification_service.listener;

import com.library.notification_service.event.BorrowNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j  // Lombok: adds logging
public class BorrowNotificationListener {

    @RabbitListener(queues = "borrow.notifications")
    public void handleBorrowNotification(BorrowNotificationEvent event) {
        log.info("==============================================");
        log.info("📚 NEW BORROW NOTIFICATION RECEIVED!");
        log.info("==============================================");
        log.info("User: {}", event.getUsername());
        log.info("Book: {}", event.getBookTitle());
        log.info("Borrow ID: {}", event.getBorrowId());
        log.info("Borrowed on: {}", event.getBorrowDate());
        log.info("Due date: {}", event.getDueDate());
        log.info("Message: {}", event.getMessage());
        log.info("==============================================");

        // In real application, you would:
        // - Send email
        // - Send SMS
        // - Push notification
        // - Save to notification database

        // For now, we just log it
        sendEmailNotification(event);
    }

    private void sendEmailNotification(BorrowNotificationEvent event) {
        // Simulate sending email
        log.info("✉️ Sending email to: {}", event.getUsername());
        log.info("Subject: Book Borrowed Successfully");
        log.info("Body: {}", event.getMessage());
        log.info("Please return by: {}", event.getDueDate());
    }
}