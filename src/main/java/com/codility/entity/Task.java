package com.codility.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "TASKS")
@EqualsAndHashCode
public class Task implements Serializable {
    
    @Id
    @GeneratedValue
    private UUID id;
    
    private String author;
    
    @Lob
    private String content;
    
    private Task() {}
    
    public Task(String author, String content) {
        this.author = author;
        this.content = content;
    }
    
    public Task(UUID id, String author, String content) {
        this(author, content);
        this.id = id;
    }
    
    public UUID getId() {
        return id;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public String getContent() {
        return content;
    }
}