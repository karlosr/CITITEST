package com.codility.repository;

import com.codility.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends CrudRepository<User, UUID> {
    
    // Métodos personalizados de consulta
    Optional<User> findById(UUID id);
    
    User save(User entity);
    
    boolean existsById(UUID id);
    
    void deleteById(UUID id);
    
    // Métodos adicionales
    Optional<User> findByName(String name);
    
    List<User> findByNameContaining(String name);
    
    boolean existsByName(String name);
    
    // Método para obtener todos como List (ya que CrudRepository devuelve Iterable)
    List<User> findAll();
}