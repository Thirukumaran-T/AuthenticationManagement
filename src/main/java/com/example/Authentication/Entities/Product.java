package com.example.Authentication.Entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public String name;

    public String description;

    @Column(nullable = false)
    public Double price;

    @Column(nullable = false)
    public Integer stock;

    public LocalDateTime createdAt = LocalDateTime.now();
}
