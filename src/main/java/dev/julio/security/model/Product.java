package dev.julio.security.model;

import dev.julio.security.dtos.ProductRequestDto;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.util.UUID;

@Entity(name = "product")
@Table(name = "product")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private Integer price;

    public Product(@Valid ProductRequestDto product) {
        this.name = product.name();
        this.price = product.price();
    }
}
