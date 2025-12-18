package com.onlineshop.entities;

import jakarta.persistence.*;

@Embeddable
public class ProductQuantityPair {
    private Integer productId;
    private Integer quantity;

    public ProductQuantityPair() {}
    public ProductQuantityPair(Integer productId, Integer quantity) { this.productId = productId; this.quantity = quantity; }
    public Integer getProductId() { return productId; }
    public Integer getQuantity() { return quantity; }
}
