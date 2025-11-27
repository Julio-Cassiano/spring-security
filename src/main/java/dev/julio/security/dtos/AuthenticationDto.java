package dev.julio.security.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record AuthenticationDto(
        @NotEmpty(message = "Username é obrigatório")
        String username,
        @NotNull(message = "Senha é obrigatoria")
        String password
){}
