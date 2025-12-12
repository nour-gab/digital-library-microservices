package com.library.borrow_service.repository;

import com.library.borrow_service.model.Borrow;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface BorrowRepository extends ReactiveCrudRepository<Borrow, Long> {

    Flux<Borrow> findByUsername(String username);

    Flux<Borrow> findByStatus(String status);

    Flux<Borrow> findByBookId(Long bookId);
}