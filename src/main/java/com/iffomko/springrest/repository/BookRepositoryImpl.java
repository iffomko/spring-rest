package com.iffomko.springrest.repository;
import com.iffomko.springrest.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final List<Book> bookContainer;

    @Autowired
    public BookRepositoryImpl(List<Book> bookContainer) {
        this.bookContainer = bookContainer;
    }

    @Override
    public void create(Book book) {
        bookContainer.add(book);
    }

    @Override
    public Book read(Long id) {
        return bookContainer.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Book book) {
        Optional<Book> existingBook = bookContainer.stream()
                .filter(b -> b.getId().equals(book.getId()))
                .findFirst();

        existingBook.ifPresent(b -> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setYear(book.getYear());
            b.setIsbn(book.getIsbn());
        });
    }

    @Override
    public void delete(Long id) {
        bookContainer.removeIf(book -> book.getId().equals(id));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(bookContainer);
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return bookContainer.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByYear(Integer year) {
        return bookContainer.stream()
                .filter(book -> book.getYear().equals(year))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByTitleContainingIgnoreCase(String title) {
        return bookContainer.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByYearGreaterThan(Integer year) {
        return bookContainer.stream()
                .filter(book -> book.getYear() > year)
                .collect(Collectors.toList());
    }
}
