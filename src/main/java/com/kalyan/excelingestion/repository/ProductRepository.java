package com.kalyan.excelingestion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kalyan.excelingestion.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}