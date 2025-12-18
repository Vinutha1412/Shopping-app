package com.onlineshop.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type")
public abstract class User {
    @Id
    private Integer userId;
    private String username;
    private String email;

    public User() {}
    public User(Integer userId, String username, String email) {
        this.userId = userId; this.username = username; this.email = email;
    }
    public Integer getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
