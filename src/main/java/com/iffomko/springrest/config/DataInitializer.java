package com.iffomko.springrest.config;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public List<Book> bookContainer() {
        return new ArrayList<>();
    }

    @Bean
    public CommandLineRunner initData(BookRepository bookRepository, List<Book> bookContainer) {
        return args -> {
            if (bookContainer.isEmpty()) {
                bookRepository.create(new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald", 1925, "978-0-7432-7356-5"));
                bookRepository.create(new Book(2L, "To Kill a Mockingbird", "Harper Lee", 1960, "978-0-06-112008-4"));
                bookRepository.create(new Book(3L, "1984", "George Orwell", 1949, "978-0-452-28423-4"));
                bookRepository.create(new Book(4L, "Pride and Prejudice", "Jane Austen", 1813, "978-0-14-143951-8"));
                bookRepository.create(new Book(5L, "The Catcher in the Rye", "J.D. Salinger", 1951, "978-0-316-76948-0"));

                System.out.println("Sample data initialized with " + bookContainer.size() + " books");
            }
        };
    }
}