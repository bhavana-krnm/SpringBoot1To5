package com.example.Task5.DAO;

import com.example.Task5.Entity.Product;
import com.example.Task5.Repository.ProductRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductDAO {
    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository=repository;
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Optional<Product> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Product product) {
        repository.delete(product);
    }

    public List<Product> findByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Product> findByQuantityLessThan(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }
}