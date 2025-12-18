package com.onlineshop.controllers;

import org.springframework.web.bind.annotation.*;
import com.onlineshop.services.CustomerService;
import com.onlineshop.entities.Customer;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService svc;
    public CustomerController(CustomerService svc){ this.svc = svc; }

    @PostMapping
    public Customer add(@RequestBody Customer c){ return svc.addCustomer(c); }

    @GetMapping
    public List<Customer> all(){ return svc.getAll(); }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Integer id){ return svc.getCustomer(id); }
}
