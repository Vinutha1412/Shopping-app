package com.onlineshop.controllers;

import org.springframework.web.bind.annotation.*;
import com.onlineshop.services.ProductService;
import com.onlineshop.entities.Product;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService svc;
    public ProductController(ProductService svc){ this.svc = svc; }

    @PostMapping
    public Product add(@RequestBody Product p){ return svc.addProduct(p); }

    @GetMapping
    public List<Product> all(){ return svc.getAll(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Integer id){ return svc.getProduct(id); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){ svc.removeProduct(id); }
}
