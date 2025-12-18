package com.onlineshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.onlineshop.entities.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {}
