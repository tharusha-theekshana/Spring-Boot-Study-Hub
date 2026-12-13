package com.example.spring_boot_study_hub.Configuration;

import com.example.spring_boot_study_hub.Entity.Author;
import com.example.spring_boot_study_hub.Entity.Book;
import com.example.spring_boot_study_hub.Repositories.AuthorRepository;
import com.example.spring_boot_study_hub.Repositories.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(AuthorRepository authorRepository,BookRepository bookRepository) {
        return args -> {
            if (authorRepository.count() > 0) {
                return;
            }

            createAuthorWithBook(authorRepository, bookRepository, "George Orwell", "1984");
            createAuthorWithBook(authorRepository, bookRepository, "J.R.R. Tolkien", "The Hobbit");
            createAuthorWithBook(authorRepository, bookRepository, "Jane Austen", "Pride and Prejudice");
            createAuthorWithBook(authorRepository, bookRepository, "Agatha Christie", "Murder on the Orient Express");
            createAuthorWithBook(authorRepository, bookRepository, "Gabriel Garcia Marquez", "One Hundred Years of Solitude");
            createAuthorWithBook(authorRepository, bookRepository, "Haruki Murakami", "Norwegian Wood");
        };
    }

    private void createAuthorWithBook(AuthorRepository authorRepository,
                                      BookRepository bookRepository,
                                      String authorName,
                                      String bookTitle) {
        Author author = new Author();
        author.setName(authorName);
        author = authorRepository.save(author);

        Book book = new Book();
        book.setTitle(bookTitle);
        book.setAuthor(author);
        bookRepository.save(book);
    }
}