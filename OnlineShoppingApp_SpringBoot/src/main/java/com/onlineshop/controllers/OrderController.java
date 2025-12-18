package com.onlineshop.controllers;

import org.springframework.web.bind.annotation.*;
import com.onlineshop.services.OrderService;
import com.onlineshop.entities.Order;
import com.onlineshop.entities.ProductQuantityPair;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService svc;
    public OrderController(OrderService svc){ this.svc = svc; }

    @PostMapping("/place/{customerId}")
    public Order place(@PathVariable Integer customerId, @RequestBody List<ProductQuantityPair> items){
        return svc.placeOrder(customerId, items);
    }

    @GetMapping
    public List<Order> all(){ return svc.getAll(); }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id){ return svc.getById(id); }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam String status){
        return svc.updateStatus(id, status);
    }
}
