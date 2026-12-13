package com.example.spring_boot_study_hub.Repositories;

import com.example.spring_boot_study_hub.Entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author,Long> {
}
