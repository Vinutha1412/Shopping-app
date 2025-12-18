package com.onlineshop.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {
    public Admin() {}
    public Admin(Integer userId, String username, String email) {
        super(userId, username, email);
    }
}
