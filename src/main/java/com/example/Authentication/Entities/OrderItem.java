package com.example.Authentication.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public Long productId;

    @Column(nullable = false)
    public Integer quantity;

    @Column(nullable = false)
    public Double price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonBackReference
    public Order order;
}
