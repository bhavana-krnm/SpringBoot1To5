package com.example.Task5.Repository;

import com.example.Task5.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    List<Product> findByCategory(String category);
    List<Product> findByQuantityLessThan(int quantity);
}