package com.example.Task11.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.Task11.Entity.FoodOrder;
import com.example.Task11.Service.FoodOrderService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {
    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service=service;
    }

    @PostMapping
    public FoodOrder addOrder(@RequestBody FoodOrder order) {
        return service.addOrder(order);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        FoodOrder order=service.getOrderById(id);
        if(order==null) {
            return ResponseEntity.status(404).body("Order not found");
        }
        return ResponseEntity.ok(order);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable int id,@RequestBody FoodOrder order) {
        FoodOrder updated=service.updateOrder(id,order);
        if(updated==null) {
            return ResponseEntity.status(404).body("Order not found");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id) {
        if(!service.deleteOrder(id)) {
            return ResponseEntity.status(404).body("Order not found");
        }
        return ResponseEntity.ok("Order deleted successfully");
    }

    @GetMapping("/phone/{phoneNumber}")
    public List<FoodOrder> getByPhoneNumber(@PathVariable String phoneNumber) {
        return service.getByPhoneNumber(phoneNumber);
    }

    @GetMapping("/status/{orderStatus}")
    public List<FoodOrder> getByOrderStatus(@PathVariable String orderStatus) {
        return service.getByOrderStatus(orderStatus);
    }

    @GetMapping("/amount/above500")
    public List<FoodOrder> getOrdersAbove500() {
        return service.getOrdersAbove500();
    }

   @PutMapping("/{id}/status")
public FoodOrder updateStatus(@PathVariable int id,@RequestBody Map<String,String> body) {
    return service.updateStatus(id,body.get("orderStatus"));
}
}