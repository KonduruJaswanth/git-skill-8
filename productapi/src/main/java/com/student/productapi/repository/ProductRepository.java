package com.student.productapi.repository;

import com.student.productapi.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Derived methods
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    // JPQL
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> getSorted();

    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> getExpensive(@Param("price") double price);

    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getByCategoryJPQL(@Param("category") String category);
}