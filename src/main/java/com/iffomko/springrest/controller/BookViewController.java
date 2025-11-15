package com.iffomko.springrest.controller;

import com.iffomko.springrest.entity.Book;
import com.iffomko.springrest.repository.BookRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/books/view")
public class BookViewController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/list")
    public String bookListView(Model model) {
        List<Book> books = bookRepository.findAll();
        model.addAttribute("books", books);
        model.addAttribute("author", null);
        model.addAttribute("searchTitle", null);
        return "bookList";
    }

    @GetMapping("/by-author")
    public String booksByAuthorView(
            @Parameter(description = "Author name to filter by", example = "F. Scott Fitzgerald")
            @RequestParam String author,
            Model model) {
        List<Book> books = bookRepository.findByAuthor(author);
        model.addAttribute("books", books);
        model.addAttribute("author", author);
        model.addAttribute("searchTitle", null);
        return "bookList";
    }

    @GetMapping("/search")
    public String searchBooksView(
            @Parameter(description = "Title text to search for", example = "Great")
            @RequestParam String title,
            Model model) {
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);
        model.addAttribute("books", books);
        model.addAttribute("author", null);
        model.addAttribute("searchTitle", title);
        return "bookList";
    }
}