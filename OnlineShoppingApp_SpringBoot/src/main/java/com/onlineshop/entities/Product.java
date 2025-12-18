package com.onlineshop.entities;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
public class Product {
    @Id
    private Integer productId;
    private String name;
    private Double price;
    private Integer stockQuantity;

    public Product() {}
    public Product(Integer productId, String name, Double price, Integer stockQuantity) {
        this.productId = productId; this.name = name; this.price = price; this.stockQuantity = stockQuantity;
    }
    public Integer getProductId() { return productId; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void reduceStock(int qty) { this.stockQuantity -= qty; }
    public void increaseStock(int qty) { this.stockQuantity += qty; }
    @Override public boolean equals(Object o){ if(this==o) return true; if(!(o instanceof Product)) return false; return Objects.equals(productId, ((Product)o).productId);}
    @Override public int hashCode(){ return Objects.hash(productId); }
}
