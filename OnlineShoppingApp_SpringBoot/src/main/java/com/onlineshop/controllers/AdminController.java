package com.onlineshop.controllers;

import org.springframework.web.bind.annotation.*;
import com.onlineshop.services.AdminService;
import com.onlineshop.entities.Admin;
import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {
    private final AdminService svc;
    public AdminController(AdminService svc){ this.svc = svc; }

    @PostMapping
    public Admin add(@RequestBody Admin a){ return svc.add(a); }

    @GetMapping
    public List<Admin> all(){ return svc.getAll(); }
}
