package com.onlineshop.services;

import org.springframework.stereotype.Service;
import com.onlineshop.repositories.OrderRepository;
import com.onlineshop.repositories.ProductRepository;
import com.onlineshop.repositories.CustomerRepository;
import com.onlineshop.entities.*;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo, CustomerRepository customerRepo) {
        this.orderRepo = orderRepo; this.productRepo = productRepo; this.customerRepo = customerRepo;
    }

    public Order placeOrder(Integer customerId, List<ProductQuantityPair> items) {
        Customer customer = customerRepo.findById(customerId).orElse(null);
        if (customer == null) return null;
        for (ProductQuantityPair pq : items) {
            Product p = productRepo.findById(pq.getProductId()).orElse(null);
            if (p == null || p.getStockQuantity() < pq.getQuantity()) {
                return null;
            }
        }
        for (ProductQuantityPair pq : items) {
            Product p = productRepo.findById(pq.getProductId()).get();
            p.reduceStock(pq.getQuantity());
            productRepo.save(p);
        }
        Order order = new Order(customer, items);
        orderRepo.save(order);
        customer.getOrders().add(order);
        customerRepo.save(customer);
        return order;
    }

    public List<Order> getAll(){ return orderRepo.findAll(); }
    public Order getById(Long id){ return orderRepo.findById(id).orElse(null); }
    public Order updateStatus(Long id, String status){
        Order o = orderRepo.findById(id).orElse(null);
        if(o==null) return null;
        o.setStatus(status);
        return orderRepo.save(o);
    }
}
