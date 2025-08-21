package com.example.productapi.repository;

import com.example.productapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByReleaseDate(String releaseDate);

    List<Product> findByCategoryNameAndBrandNameAndPriceGreaterThan(String category, String brand, double price);

    Page<Product> findByCategoryName(String category, Pageable pageable);

    // New methods for Step 7
    Optional<Product> findByProductId(String productId);
    void deleteByProductId(String productId);
}