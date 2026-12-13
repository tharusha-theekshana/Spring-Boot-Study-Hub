package com.example.spring_boot_study_hub.Services;

import com.example.spring_boot_study_hub.Dto.BookInput;
import com.example.spring_boot_study_hub.Entity.Author;
import com.example.spring_boot_study_hub.Entity.Book;
import com.example.spring_boot_study_hub.Repositories.AuthorRepository;
import com.example.spring_boot_study_hub.Repositories.BookRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private BookRepository bookRepository;
    private AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by id
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // BookService (add to your existing one)
    public List<Book> getBooksByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    public Book addBook(@Argument BookInput bookInput) {
        Optional<Author> authorOptional = authorRepository.findById(bookInput.authorId());

        Author author = authorOptional.orElseThrow();

        Book book = new Book();
        book.setTitle(bookInput.title());
        book.setAuthor(author);

        return bookRepository.save(book);
    }

}
