package com.onlineshop.services;

import org.springframework.stereotype.Service;
import com.onlineshop.repositories.AdminRepository;
import com.onlineshop.entities.Admin;
import java.util.List;

@Service
public class AdminService {
    private final AdminRepository repo;
    public AdminService(AdminRepository repo) { this.repo = repo; }

    public Admin add(Admin a){ return repo.save(a); }
    public List<Admin> getAll(){ return repo.findAll(); }
}
