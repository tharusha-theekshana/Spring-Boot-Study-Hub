package com.example.spring_boot_study_hub.Controller;

import com.example.spring_boot_study_hub.Dto.BookInput;
import com.example.spring_boot_study_hub.Entity.Book;
import com.example.spring_boot_study_hub.Services.BookService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @QueryMapping
    public List<Book> books() {
        return bookService.getAllBooks();
    }

    @QueryMapping
    public Optional<Book> book(@Argument Long id) {
        return bookService.getBookById(id);
    }

    @QueryMapping
    public List<Book> booksByAuthor(@Argument Long authorId) {
        return bookService.getBooksByAuthorId(authorId);
    }

    @MutationMapping
    public Book addBook(@Argument BookInput bookInput) {
        return bookService.addBook(bookInput);
    }
}
