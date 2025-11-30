package com.codility.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "USERS")
@EqualsAndHashCode
public class User implements Serializable {
    
    @Id
    @GeneratedValue
    private UUID id;
    
    private String name;
    
    private User() {}
    
    public User(String name) {
        this.name = name;
    }
    
    public UUID getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
}