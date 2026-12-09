package com.example.Task11.Service;

import org.springframework.stereotype.Service;
import com.example.Task11.DAO.FoodOrderDAO;
import com.example.Task11.Entity.FoodOrder;
import java.util.List;

@Service
public class FoodOrderService {
    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao=dao;
    }

    public FoodOrder addOrder(FoodOrder order) {
        return dao.save(order);
    }

    public List<FoodOrder> getAllOrders() {
        return dao.findAll();
    }

    public FoodOrder getOrderById(int id) {
        return dao.findById(id).orElse(null);
    }

    public FoodOrder updateOrder(int id,FoodOrder order) {
        FoodOrder existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        order.setOrderId(id);
        return dao.save(order);
    }

    public boolean deleteOrder(int id) {
        FoodOrder order=dao.findById(id).orElse(null);

        if(order==null) {
            return false;
        }

        dao.delete(order);
        return true;
    }

    public List<FoodOrder> getByPhoneNumber(String phoneNumber) {
        return dao.findByPhoneNumber(phoneNumber);
    }

    public List<FoodOrder> getByOrderStatus(String orderStatus) {
        return dao.findByOrderStatus(orderStatus);
    }

    public List<FoodOrder> getOrdersAbove500() {
        return dao.findByTotalAmountGreaterThan(500);
    }

    public FoodOrder updateStatus(int id,String status) {
        FoodOrder order=dao.findById(id).orElse(null);

        if(order==null) {
            return null;
        }

        if(!status.equals("PREPARING") && !status.equals("READY") && !status.equals("DELIVERED")) {
            throw new IllegalArgumentException("Invalid order status");
        }

        order.setOrderStatus(status);
        return dao.save(order);
    }
}