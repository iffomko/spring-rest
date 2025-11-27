package com.iffomko.springrest.service;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.exception.ResourceNotFoundException;
import com.iffomko.springrest.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Book sampleBook;

    @BeforeEach
    void setUp() {
        sampleBook = new Book(1L, "Test", "Author", 2000, "ISBN");
    }

    @Test
    void getBooksByAuthorReturnsBooks() {
        when(bookRepository.findByAuthor("Author")).thenReturn(List.of(sampleBook));

        List<Book> books = bookService.getBooksByAuthor("Author");

        assertThat(books).hasSize(1).contains(sampleBook);
        verify(bookRepository).findByAuthor("Author");
    }

    @Test
    void getBooksByAuthorThrowsWhenEmpty() {
        when(bookRepository.findByAuthor("Unknown")).thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class, () -> bookService.getBooksByAuthor("Unknown"));
    }

    @Test
    void searchBooksThrowsOnBlankTitle() {
        assertThrows(IllegalArgumentException.class, () -> bookService.searchBooks("  "));
        verifyNoInteractions(bookRepository);
    }

    @Test
    void createBookValidatesAndDelegates() {
        bookService.createBook(sampleBook);

        ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository).create(bookCaptor.capture());
        assertThat(bookCaptor.getValue().getTitle()).isEqualTo("Test");
    }

    @Test
    void createBookThrowsWhenTitleMissing() {
        Book invalidBook = new Book(2L, "", "Author", 2001, "ISBN2");

        assertThrows(IllegalArgumentException.class, () -> bookService.createBook(invalidBook));
        verify(bookRepository, never()).create(any());
    }

    @Test
    void getBookByIdThrowsWhenNotFound() {
        when(bookRepository.read(99L)).thenReturn(null);

        assertThrows(ResourceNotFoundException.class, () -> bookService.getBookById(99L));
    }

    @Test
    void updateBookUsesExistingId() {
        Book updated = new Book(null, "New Title", "Author", 2005, "ISBN");
        when(bookRepository.read(1L)).thenReturn(sampleBook);

        Book result = bookService.updateBook(1L, updated);

        assertThat(result.getId()).isEqualTo(sampleBook.getId());
        verify(bookRepository).update(updated);
    }
}

