package com.onlineshop.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("CUSTOMER")
public class Customer extends User {

    private String address;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();

    public Customer() {}
    public Customer(Integer userId, String username, String email, String address) {
        super(userId, username, email);
        this.address = address;
    }

    public String getAddress() { return address; }
    public List<Order> getOrders() { return orders; }
}
