package com.library.book_service.service;

import com.library.book_service.dto.BookRequest;
import com.library.book_service.dto.BookResponse;
import com.library.book_service.model.Book;
import com.library.book_service.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // Create a new book
    @Transactional
    public BookResponse createBook(BookRequest request) {
        // Check if ISBN already exists
        if (bookRepository.findByIsbn(request.getIsbn()).isPresent()) {
            throw new RuntimeException("Book with ISBN " + request.getIsbn() + " already exists");
        }

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setCategory(request.getCategory());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies()); // Initially all copies are available
        book.setDescription(request.getDescription());

        Book savedBook = bookRepository.save(book);
        return mapToResponse(savedBook);
    }

    // Get all books
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get book by ID
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        return mapToResponse(book);
    }

    // Search books by title
    public List<BookResponse> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Search books by author
    public List<BookResponse> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get books by category
    public List<BookResponse> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Update book
    @Transactional
    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setCategory(request.getCategory());
        book.setDescription(request.getDescription());

        // Update total copies (maintain the borrowed count)
        int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies() - borrowedCopies);

        Book updatedBook = bookRepository.save(book);
        return mapToResponse(updatedBook);
    }

    // Delete book
    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        if (book.getAvailableCopies() < book.getTotalCopies()) {
            throw new RuntimeException("Cannot delete book. Some copies are currently borrowed.");
        }

        bookRepository.delete(book);
    }

    // Update available copies (called by borrow service)
    @Transactional
    public void updateAvailableCopies(Long bookId, int change) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + bookId));

        int newAvailable = book.getAvailableCopies() + change;

        if (newAvailable < 0) {
            throw new RuntimeException("No available copies");
        }

        if (newAvailable > book.getTotalCopies()) {
            throw new RuntimeException("Cannot have more available copies than total copies");
        }

        book.setAvailableCopies(newAvailable);
        bookRepository.save(book);
    }

    // Helper method to map Book entity to BookResponse
    private BookResponse mapToResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());
        response.setCategory(book.getCategory());
        response.setTotalCopies(book.getTotalCopies());
        response.setAvailableCopies(book.getAvailableCopies());
        response.setDescription(book.getDescription());
        response.setIsAvailable(book.getAvailableCopies() > 0);
        return response;
    }
}