package com.codility.repository;

import com.codility.entity.Task;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends CrudRepository<Task, UUID> {
    
    // Métodos heredados principales
    Optional<Task> findById(UUID id);
    
    Task save(Task entity);
    
    boolean existsById(UUID id);
    
    void deleteById(UUID id);
    
    // Métodos personalizados de consulta
    List<Task> findByAuthor(String author);
    
    List<Task> findByAuthorContaining(String author);
    
    List<Task> findByContentContaining(String content);
    
    boolean existsByAuthor(String author);
    
    // Método para obtener todos como List
    List<Task> findAll();
}