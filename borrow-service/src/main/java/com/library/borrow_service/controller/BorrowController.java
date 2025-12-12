package com.library.borrow_service.controller;

import com.library.borrow_service.dto.BorrowRequest;
import com.library.borrow_service.model.Borrow;
import com.library.borrow_service.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping
    public Mono<ResponseEntity<Borrow>> borrowBook(@RequestBody BorrowRequest request) {
        return borrowService.borrowBook(request)
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    @GetMapping("/user/{username}")
    public Flux<Borrow> getUserBorrows(@PathVariable String username) {
        return borrowService.getUserBorrows(username);
    }

    @GetMapping("/active")
    public Flux<Borrow> getActiveBorrows() {
        return borrowService.getActiveBorrows();
    }

    @PutMapping("/{id}/return")
    public Mono<ResponseEntity<Borrow>> returnBook(@PathVariable Long id) {
        return borrowService.returnBook(id)
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.badRequest().build());
    }
}