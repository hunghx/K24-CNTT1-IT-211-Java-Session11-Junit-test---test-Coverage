package com.example.restapi.repository;

import com.example.restapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

    Optional<Product> findByIdAndQuantityGreaterThan(Long id, Integer quantity);

    Optional<Product> findBySku(String sku);

    List<Product> findByCategory(String category);

    List<Product> findByIsActiveTrue();

    @Query("SELECT p FROM Product p WHERE p.isActive = true AND (:name IS NULL OR p.name ILIKE CONCAT('%', :name, '%'))")
    List<Product> findActiveProductsByName(@Param("name") String name);
}

