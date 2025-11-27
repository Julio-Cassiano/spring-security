package dev.julio.security.dtos;

import dev.julio.security.model.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRegisterDto(
        @NotBlank(message = "Username é obrigatorio")
        String username,
        @NotNull(message = "Password é obrigatorio")
        String password,
        UserRole role
){}
