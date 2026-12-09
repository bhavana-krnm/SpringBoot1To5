package com.example.Task5.Service;

import com.example.Task5.DAO.ProductDAO;
import com.example.Task5.Entity.Product;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao=dao;
    }

    public Product addProduct(Product product) {
        return dao.save(product);
    }

    public List<Product> getAllProducts() {
        return dao.findAll();
    }

    public Product getProductById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Product updateProduct(int id,Product product) {
        Product existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        product.setProductId(id);
        return dao.save(product);
    }

    public boolean deleteProduct(int id) {
        Product product=dao.findById(id).orElse(null);

        if(product==null) {
            return false;
        }

        dao.delete(product);
        return true;
    }

    public List<Product> getProductsByCategory(String category) {
        return dao.findByCategory(category);
    }

    public List<Product> getLowStockProducts() {
        return dao.findByQuantityLessThan(10);
    }

    public Product updatePriceAndQuantity(int id,double price,int quantity) {
        Product product=dao.findById(id).orElse(null);

        if(product==null) {
            return null;
        }

        product.setPrice(price);
        product.setQuantity(quantity);

        return dao.save(product);
    }

    public double getTotalInventoryValue() {
        double total=0;

        for(Product product:dao.findAll()) {
            total+=product.getPrice()*product.getQuantity();
        }

        return total;
    }
}