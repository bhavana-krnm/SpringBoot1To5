package com.example.Task5.Controller;

import com.example.Task5.Entity.Product;
import com.example.Task5.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service=service;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable int id) {
        Product product=service.getProductById(id);

        if(product==null) {
            return ResponseEntity.status(404).body("Product ID not found");
        }

        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,@RequestBody Product product) {
        Product updated=service.updateProduct(id,product);

        if(updated==null) {
            return ResponseEntity.status(404).body("Product ID not found");
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id) {
        if(!service.deleteProduct(id)) {
            return ResponseEntity.status(404).body("Product ID not found");
        }

        return ResponseEntity.ok("Product deleted successfully");
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return service.getProductsByCategory(category);
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {
        return service.getLowStockProducts();
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<?> updatePriceAndQuantity(
            @PathVariable int id,@RequestBody Product product) {

        Product updated=service.updatePriceAndQuantity(
            id,product.getPrice(),product.getQuantity()
        );

        if(updated==null) {
            return ResponseEntity.status(404).body("Product ID not found");
        }

        return ResponseEntity.ok(updated);
    }

    @GetMapping("/total-value")
    public double getTotalInventoryValue() {
        return service.getTotalInventoryValue();
    }
}