package com.citi.controller;

import com.codility.entity.Author;
import com.codility.cache.AuthorService;
import com.codility.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorRepository authorRepository;
    
    @Autowired
    private AuthorService authorService;

    @GetMapping
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable UUID id) {
        Author author = authorService.findBy(id);
        return author != null ? ResponseEntity.ok(author) : ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
        return authorRepository.save(author);
    }
    
    @PostMapping("/simple")
    public Author createAuthorByName(@RequestParam String name) {
        Author author = new Author(name);
        return authorRepository.save(author);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable UUID id, @RequestBody Author authorDetails) {
        return authorRepository.findById(id)
            .map(author -> {
                // Como Author no tiene setter, necesitamos crear una nueva instancia
                Author updatedAuthor = new Author(authorDetails.getName());
                authorRepository.deleteById(id);
                return authorRepository.save(updatedAuthor);
            })
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable UUID id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public List<Author> searchAuthorsByName(@RequestParam String name) {
        return authorRepository.findByNameContaining(name);
    }
    
    @GetMapping("/count")
    public long getAuthorCount() {
        return authorRepository.count();
    }
}