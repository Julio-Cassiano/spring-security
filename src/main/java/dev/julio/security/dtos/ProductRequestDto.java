package dev.julio.security.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequestDto(
        @NotBlank(message = "Nome é obrigatorio")
        String name,
        @NotNull(message = "Preço é obrigatorio")
        Integer price
){}
