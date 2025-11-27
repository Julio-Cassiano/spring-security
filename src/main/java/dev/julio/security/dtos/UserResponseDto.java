package dev.julio.security.dtos;

import dev.julio.security.model.Product;
import dev.julio.security.model.User;
import dev.julio.security.model.UserRole;

import java.util.UUID;

public record UserResponseDto(
        UUID id,
        String usrename,
        UserRole role,
        String password
) {

    public static UserResponseDto fromEntity(User user){
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getPassword()
        );
    }
}