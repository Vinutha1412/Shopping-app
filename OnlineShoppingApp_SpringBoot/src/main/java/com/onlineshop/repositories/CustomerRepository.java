package com.onlineshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.onlineshop.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {}
