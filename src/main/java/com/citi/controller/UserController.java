package com.citi.controller;

import com.codility.entity.User;
import com.codility.cache.UserService;
import com.codility.dto.UserRequest;
import com.codility.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable UUID id, @RequestParam(defaultValue = "false") boolean isVip) {
        UserRequest request = new UserRequest(isVip, id);
        User user = userService.findBy(request);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }
    
    @PostMapping("/simple")
    public User createUserByName(@RequestParam String name) {
        User user = new User(name);
        return userRepository.save(user);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable UUID id, @RequestBody User userDetails) {
        return userRepository.findById(id)
            .map(user -> {
                User updatedUser = new User(userDetails.getName());
                // Como User no tiene setter, necesitamos crear una nueva instancia
                userRepository.deleteById(id);
                return userRepository.save(updatedUser);
            })
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable UUID id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public List<User> searchUsersByName(@RequestParam String name) {
        return userRepository.findByNameContaining(name);
    }
    
    @GetMapping("/count")
    public long getUserCount() {
        return userRepository.count();
    }
}