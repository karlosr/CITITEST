package com.codility.repository;

import com.codility.entity.Author;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuthorRepository extends CrudRepository<Author, UUID> {
    
    // Métodos personalizados de consulta
    Optional<Author> findById(UUID id);
    
    Author save(Author entity);
    
    boolean existsById(UUID id);
    
    void deleteById(UUID id);
    
    // Métodos adicionales
    Optional<Author> findByName(String name);
    
    List<Author> findByNameContaining(String name);
    
    boolean existsByName(String name);
    
    // Método para obtener todos como List
    List<Author> findAll();
}