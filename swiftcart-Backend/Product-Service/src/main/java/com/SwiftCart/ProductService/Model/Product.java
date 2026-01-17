package com.SwiftCart.ProductService.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "products")
public  class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String slug;


    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "image_url")
    private List<String> images;

    private String brand;

    private String description;

    private double price;

    private double rating;

    private int ratingCount;

    private boolean isFeatured;

    private LocalDateTime createdAt;

    private int stock;


    @PrePersist
    protected void onCreate() {
       this.createdAt = LocalDateTime.now();
    }
}
