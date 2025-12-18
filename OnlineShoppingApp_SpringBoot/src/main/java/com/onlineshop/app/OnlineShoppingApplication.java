package com.onlineshop.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.onlineshop.entities.*;
import com.onlineshop.repositories.*;

@SpringBootApplication
public class OnlineShoppingApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineShoppingApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProductRepository productRepo, AdminRepository adminRepo, com.onlineshop.repositories.CustomerRepository customerRepo) {
        return args -> {
            productRepo.save(new Product(101, "T-Shirt", 560.0, 100));
            productRepo.save(new Product(102, "Trouser", 1400.0, 50));
            adminRepo.save(new Admin(1, "admin", "admin@shop.com"));
            customerRepo.save(new Customer(1001, "Aniket", "aniket@gmail.com", "Nashik"));
            customerRepo.save(new Customer(1002, "Pooja", "pooja@gmail.com", "Pune"));
        };
    }
}
