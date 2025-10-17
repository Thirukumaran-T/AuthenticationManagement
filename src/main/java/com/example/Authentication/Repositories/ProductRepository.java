package com.example.Authentication.Repositories;

import com.example.Authentication.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
