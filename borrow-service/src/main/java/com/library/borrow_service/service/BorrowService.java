package com.library.borrow_service.service;

import com.library.borrow_service.config.RabbitMQConfig;
import com.library.borrow_service.dto.BookDto;
import com.library.borrow_service.dto.BorrowRequest;
import com.library.borrow_service.event.BorrowNotificationEvent;
import com.library.borrow_service.model.Borrow;
import com.library.borrow_service.repository.BorrowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final WebClient.Builder webClientBuilder;
    private final RabbitTemplate rabbitTemplate;

    // Borrow a book (Reactive!)
    public Mono<Borrow> borrowBook(BorrowRequest request) {
        // Step 1: Get book details from Book Service
        return webClientBuilder.build()
                .get()
                .uri("http://book-service/api/books/{id}", request.getBookId())
                .retrieve()
                .bodyToMono(BookDto.class)
                .flatMap(book -> {
                    // Step 2: Check if book is available
                    if (!book.getAvailable()) {
                        return Mono.error(new RuntimeException("Book is not available!"));
                    }

                    // Step 3: Decrease book availability
                    return webClientBuilder.build()
                            .put()
                            .uri("http://book-service/api/books/{id}/decrease", request.getBookId())
                            .retrieve()
                            .bodyToMono(Boolean.class)
                            .flatMap(decreased -> {
                                if (!decreased) {
                                    return Mono.error(new RuntimeException("Failed to borrow book!"));
                                }

                                // Step 4: Create borrow record
                                Borrow borrow = new Borrow();
                                borrow.setBookId(request.getBookId());
                                borrow.setUsername(request.getUsername());
                                borrow.setBorrowDate(LocalDateTime.now());
                                borrow.setDueDate(LocalDateTime.now().plusDays(14));  // 2 weeks
                                borrow.setStatus("ACTIVE");

                                // Step 5: Save borrow record
                                return borrowRepository.save(borrow)
                                        .doOnSuccess(savedBorrow -> {
                                            // Step 6: Send notification to RabbitMQ
                                            BorrowNotificationEvent event = new BorrowNotificationEvent(
                                                    savedBorrow.getUsername(),
                                                    book.getTitle(),
                                                    savedBorrow.getId(),
                                                    savedBorrow.getBorrowDate(),
                                                    savedBorrow.getDueDate(),
                                                    "You have successfully borrowed: " + book.getTitle()
                                            );

                                            rabbitTemplate.convertAndSend(
                                                    RabbitMQConfig.BORROW_QUEUE,
                                                    event
                                            );
                                        });
                            });
                });
    }

    // Get all borrows for a user
    public Flux<Borrow> getUserBorrows(String username) {
        return borrowRepository.findByUsername(username);
    }

    // Get all active borrows
    public Flux<Borrow> getActiveBorrows() {
        return borrowRepository.findByStatus("ACTIVE");
    }

    // Return a book
    public Mono<Borrow> returnBook(Long borrowId) {
        return borrowRepository.findById(borrowId)
                .flatMap(borrow -> {
                    if (!"ACTIVE".equals(borrow.getStatus())) {
                        return Mono.error(new RuntimeException("Book already returned!"));
                    }

                    // Update borrow record
                    borrow.setReturnDate(LocalDateTime.now());
                    borrow.setStatus("RETURNED");

                    // Increase book availability
                    return webClientBuilder.build()
                            .put()
                            .uri("http://book-service/api/books/{id}/increase", borrow.getBookId())
                            .retrieve()
                            .bodyToMono(Void.class)
                            .then(borrowRepository.save(borrow));
                });
    }
}