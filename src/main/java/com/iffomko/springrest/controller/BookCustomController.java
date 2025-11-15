package com.iffomko.springrest.controller;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.exception.ResourceNotFoundException;
import com.iffomko.springrest.repository.BookRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/custom/books")
public class BookCustomController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/by-author/{author}")
    public ResponseEntity<List<Book>> getBooksByAuthor(
            @Parameter(description = "Author's full name", example = "F. Scott Fitzgerald", required = true)
            @PathVariable String author) {
        List<Book> books = bookRepository.findByAuthor(author);
        if (books.isEmpty()) {
            throw new ResourceNotFoundException("No books found for author: " + author);
        }
        return ResponseEntity.ok(books);
    }

    @GetMapping("/by-year/{year}")
    public ResponseEntity<List<Book>> getBooksByYear(
            @Parameter(description = "Publication year", example = "1925", required = true)
            @PathVariable Integer year) {
        List<Book> books = bookRepository.findByYear(year);
        if (books.isEmpty()) {
            throw new ResourceNotFoundException("No books found for year: " + year);
        }
        return ResponseEntity.ok(books);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(
            @Parameter(description = "Title search text", example = "Great", required = true)
            @RequestParam String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Search title cannot be empty");
        }
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/recent")
    public ResponseEntity<List<Book>> getRecentBooks(
            @Parameter(description = "Minimum publication year", example = "2000")
            @RequestParam(defaultValue = "2000") Integer year) {
        List<Book> books = bookRepository.findByYearGreaterThan(year);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id) {
        Book book = bookRepository.read(id);
        if (book == null) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<String> createBook(
            @Parameter(description = "Book object to create", required = true)
            @RequestBody Book book) {
        if (book.getId() == null || book.getTitle() == null || book.getAuthor() == null) {
            throw new IllegalArgumentException("Book ID, title, and author are required");
        }
        bookRepository.create(book);
        return ResponseEntity.ok("Book created successfully with ID: " + book.getId());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateBook(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated book object", required = true)
            @RequestBody Book book) {
        Book existingBook = bookRepository.read(id);
        if (existingBook == null) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        book.setId(id); // Ensure the ID matches the path variable
        bookRepository.update(book);
        return ResponseEntity.ok("Book updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id) {
        Book existingBook = bookRepository.read(id);
        if (existingBook == null) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.delete(id);
        return ResponseEntity.ok("Book deleted successfully");
    }
}