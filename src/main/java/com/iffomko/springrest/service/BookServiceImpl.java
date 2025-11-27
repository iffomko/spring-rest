package com.iffomko.springrest.service;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.exception.ResourceNotFoundException;
import com.iffomko.springrest.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        List<Book> books = bookRepository.findByAuthor(author);
        if (books.isEmpty()) {
            throw new ResourceNotFoundException("No books found for author: " + author);
        }
        return books;
    }

    @Override
    public List<Book> getBooksByYear(Integer year) {
        List<Book> books = bookRepository.findByYear(year);
        if (books.isEmpty()) {
            throw new ResourceNotFoundException("No books found for year: " + year);
        }
        return books;
    }

    @Override
    public List<Book> searchBooks(String title) {
        if (!StringUtils.hasText(title)) {
            throw new IllegalArgumentException("Search title cannot be empty");
        }
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Book> getRecentBooks(Integer year) {
        return bookRepository.findByYearGreaterThan(year);
    }

    @Override
    public Book getBookById(Long id) {
        Book book = bookRepository.read(id);
        if (book == null) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        return book;
    }

    @Override
    public Book createBook(Book book) {
        validateBook(book);
        if (book.getId() == null) {
            throw new IllegalArgumentException("Book ID is required");
        }
        bookRepository.create(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existingBook = getBookById(id);
        book.setId(existingBook.getId());
        bookRepository.update(book);
        return book;
    }

    @Override
    public void deleteBook(Long id) {
        getBookById(id);
        bookRepository.delete(id);
    }

    private void validateBook(Book book) {
        if (book == null ||
                !StringUtils.hasText(book.getTitle()) ||
                !StringUtils.hasText(book.getAuthor())) {
            throw new IllegalArgumentException("Book title and author are required");
        }
    }
}

