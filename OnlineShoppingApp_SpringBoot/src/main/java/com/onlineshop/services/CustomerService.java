package com.onlineshop.services;

import org.springframework.stereotype.Service;
import com.onlineshop.repositories.CustomerRepository;
import com.onlineshop.entities.Customer;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) { this.repo = repo; }

    public Customer addCustomer(Customer c){ return repo.save(c); }
    public Customer getCustomer(Integer id){ return repo.findById(id).orElse(null); }
    public List<Customer> getAll(){ return repo.findAll(); }
}
