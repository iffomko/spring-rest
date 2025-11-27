package com.iffomko.springrest.service;

import com.iffomko.springrest.entity.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    List<Book> getBooksByAuthor(String author);

    List<Book> getBooksByYear(Integer year);

    List<Book> searchBooks(String title);

    List<Book> getRecentBooks(Integer year);

    Book getBookById(Long id);

    Book createBook(Book book);

    Book updateBook(Long id, Book book);

    void deleteBook(Long id);
}

