package com.onlineshop.services;

import org.springframework.stereotype.Service;
import com.onlineshop.repositories.ProductRepository;
import com.onlineshop.entities.Product;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo) { this.repo = repo; }

    public Product addProduct(Product p){ return repo.save(p); }
    public void removeProduct(Integer id){ repo.deleteById(id); }
    public Product getProduct(Integer id){ return repo.findById(id).orElse(null); }
    public List<Product> getAll(){ return repo.findAll(); }
}
