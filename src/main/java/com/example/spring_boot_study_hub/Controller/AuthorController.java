package com.example.spring_boot_study_hub.Controller;

import com.example.spring_boot_study_hub.Entity.Author;
import com.example.spring_boot_study_hub.Services.AuthorService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @QueryMapping
    public List<Author> authors() {
        return authorService.getAllAuthors();
    }

    @QueryMapping
    public Author authorById(@Argument Long id) {
        return authorService.getAuthorById(id).orElse(null);
    }
}
