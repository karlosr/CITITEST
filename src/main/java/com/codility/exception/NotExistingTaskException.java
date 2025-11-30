package com.codility.exception;

import java.util.UUID;

public class NotExistingTaskException extends RuntimeException {
    
    private final UUID id;
    
    public NotExistingTaskException(UUID id) {
        this.id = id;
    }
}