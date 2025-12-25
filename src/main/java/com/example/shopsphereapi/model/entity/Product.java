package com.example.shopsphereapi.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product extends BaseEntity {
    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    // Value Object embedded
    @Embedded
    private ProductDimensions dimensions;
}

// Create this as a separate class in the same package
@Embeddable
@Getter
@Setter
class ProductDimensions {
    private Double weight; // in kg
    private Double height; // in cm
    private Double width;  // in cm
    private Double depth;  // in cm
}