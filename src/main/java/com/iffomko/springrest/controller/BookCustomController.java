package com.iffomko.springrest.controller;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.service.BookService;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/custom/books")
public class BookCustomController {

    private final BookService bookService;

    public BookCustomController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/by-author/{author}")
    public ResponseEntity<List<Book>> getBooksByAuthor(
            @Parameter(description = "Author's full name", example = "F. Scott Fitzgerald", required = true)
            @PathVariable String author) {
        List<Book> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/by-year/{year}")
    public ResponseEntity<List<Book>> getBooksByYear(
            @Parameter(description = "Publication year", example = "1925", required = true)
            @PathVariable Integer year) {
        List<Book> books = bookService.getBooksByYear(year);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(
            @Parameter(description = "Title search text", example = "Great", required = true)
            @RequestParam String title) {
        List<Book> books = bookService.searchBooks(title);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/recent")
    public ResponseEntity<List<Book>> getRecentBooks(
            @Parameter(description = "Minimum publication year", example = "2000")
            @RequestParam(defaultValue = "2000") Integer year) {
        List<Book> books = bookService.getRecentBooks(year);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<String> createBook(
            @Parameter(description = "Book object to create", required = true)
            @RequestBody Book book) {
        Book createdBook = bookService.createBook(book);
        return ResponseEntity.ok("Book created successfully with ID: " + createdBook.getId());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateBook(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated book object", required = true)
            @RequestBody Book book) {
        bookService.updateBook(id, book);
        return ResponseEntity.ok("Book updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(
            @Parameter(description = "Book ID", example = "1", required = true)
            @PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }
}