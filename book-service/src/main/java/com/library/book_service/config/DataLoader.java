package com.library.book_service.config;

import com.library.book_service.model.Book;
import com.library.book_service.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        // Add some sample books
        if (bookRepository.count() == 0) {
            bookRepository.save(new Book(null, "Clean Code", "Robert C. Martin",
                    "978-0132350884", "Programming", 5, 5,
                    "A handbook of agile software craftsmanship"));

            bookRepository.save(new Book(null, "The Pragmatic Programmer", "Andrew Hunt",
                    "978-0135957059", "Programming", 3, 3,
                    "Your journey to mastery"));

            bookRepository.save(new Book(null, "Design Patterns", "Gang of Four",
                    "978-0201633610", "Programming", 4, 4,
                    "Elements of reusable object-oriented software"));

            bookRepository.save(new Book(null, "1984", "George Orwell",
                    "978-0451524935", "Fiction", 10, 10,
                    "A dystopian social science fiction novel"));

            bookRepository.save(new Book(null, "To Kill a Mockingbird", "Harper Lee",
                    "978-0061120084", "Fiction", 7, 7,
                    "A novel about racial injustice"));

            System.out.println("Sample books loaded!");
        }
    }
}