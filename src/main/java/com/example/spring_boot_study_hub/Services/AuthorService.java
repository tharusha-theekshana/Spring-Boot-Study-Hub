package com.example.spring_boot_study_hub.Services;

import com.example.spring_boot_study_hub.Entity.Author;
import com.example.spring_boot_study_hub.Repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Get author by id
    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }
}
