package com.codility.dto;

import java.util.UUID;

public record UserRequest(boolean isVip, UUID id) {
    
    public static UserRequest vip(UUID id) {
        return new UserRequest(true, id);
    }
    
    public static UserRequest nonVip(UUID id) {
        return new UserRequest(false, id);
    }
}