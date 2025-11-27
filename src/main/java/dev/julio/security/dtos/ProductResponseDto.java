package dev.julio.security.dtos;

import dev.julio.security.model.Product;

import java.util.UUID;

public record ProductResponseDto(
        UUID id,
        String name,
        Integer price
) {

    public static ProductResponseDto fromEntity(Product product){
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}
