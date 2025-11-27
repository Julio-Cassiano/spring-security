package dev.julio.security.controller;

import dev.julio.security.dtos.ProductRequestDto;
import dev.julio.security.dtos.ProductResponseDto;
import dev.julio.security.model.Product;
import dev.julio.security.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public ResponseEntity getAllProducts() {
        List<ProductResponseDto> productList = this.productRepository.findAll().stream()
                .map(ProductResponseDto::fromEntity).toList();

        return ResponseEntity.ok(productList);
    }

    @PostMapping
    public ResponseEntity postProduct(@RequestBody @Valid ProductRequestDto product) {
        Product newProduct = new Product(product);

        this.productRepository.save(newProduct);

        return ResponseEntity.ok().build();
    }
}
