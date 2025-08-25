package com.mourikacultures.mourikaproject.model.cart;

import com.mourikacultures.mourikaproject.model.customer.Customer;
import com.mourikacultures.mourikaproject.model.product.Product;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;


@Entity
@Table(name = "cart")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Reference to Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Reference to Customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Quantity with validation
    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
}
