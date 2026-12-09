package com.example.Task11.DAO;

import org.springframework.stereotype.Repository;
import com.example.Task11.Entity.FoodOrder;
import com.example.Task11.Repository.FoodOrderRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class FoodOrderDAO {
    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository=repository;
    }

    public FoodOrder save(FoodOrder order) {
        return repository.save(order);
    }

    public List<FoodOrder> findAll() {
        return repository.findAll();
    }

    public Optional<FoodOrder> findById(int id) {
        return repository.findById(id);
    }

    public void delete(FoodOrder order) {
        repository.delete(order);
    }

    public List<FoodOrder> findByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber);
    }

    public List<FoodOrder> findByOrderStatus(String orderStatus) {
        return repository.findByOrderStatus(orderStatus);
    }

    public List<FoodOrder> findByTotalAmountGreaterThan(double amount) {
        return repository.findByTotalAmountGreaterThan(amount);
    }
}