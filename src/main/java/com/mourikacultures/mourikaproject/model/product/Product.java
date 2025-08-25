package com.mourikacultures.mourikaproject.model.product;


import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private Double price;
    private String description;
    private String image;   // can be URL or file path
    private String packOf;  // e.g., "500g", "Pack of 2"

    @Enumerated(EnumType.STRING)
    private ProductCategory category;
}
