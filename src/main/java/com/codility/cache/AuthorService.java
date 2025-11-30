package com.codility.cache;

import com.codility.entity.Author;
import com.codility.repository.AuthorRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Cacheable(value = "authors", keyGenerator = "authorKeyGenerator", unless = "#result == null")
    public Author findBy(UUID id) {
        System.out.println("AuthorService.findBy llamado con ID: " + id);
        Author author = authorRepository.findById(id).orElse(null);
        if (author != null) {
            System.out.println("Autor encontrado: " + author.getName());
        } else {
            System.out.println("Autor no encontrado para ID: " + id);
        }
        return author;
    }
}