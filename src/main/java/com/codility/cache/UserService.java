package com.codility.cache;

import com.codility.entity.User;
import com.codility.repository.UserRepository;
import com.codility.dto.UserRequest;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(value = "users", key = "#request.id", unless = "#result == null || !#request.isVip")
    public User findBy(UserRequest request) {
        System.out.println("UserService.findBy llamado con ID: " + request.id() + ", isVip: " + request.isVip());
        User user = userRepository.findById(request.id()).orElse(null);
        if (user != null) {
            System.out.println("Usuario encontrado: " + user.getName() + ", será cacheado: " + request.isVip());
        } else {
            System.out.println("Usuario no encontrado para ID: " + request.id());
        }
        return user;
    }
}