package com.example.store.repository;

import com.example.store.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product , Long> {
    List<Product> findByCategoryId(Long categoryId);
    List<Product> findBySupplierId(Long supplierId);

    boolean existsByCategoryId(Long categoryId);
    boolean existsBySupplierId(Long supplierId);

    boolean existsByName(String name);
    boolean existsByName(String name, Long id);
}
