package com.example.Task11.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task11.Entity.FoodOrder;
import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder,Integer> {
    List<FoodOrder> findByPhoneNumber(String phoneNumber);
    List<FoodOrder> findByOrderStatus(String orderStatus);
    List<FoodOrder> findByTotalAmountGreaterThan(double amount);
}