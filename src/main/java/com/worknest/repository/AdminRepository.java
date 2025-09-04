package com.worknest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.worknest.model.Admin;
public interface AdminRepository extends org.springframework.data.jpa.repository.JpaRepository<Admin, Long> {
    Admin findByEmailAndPassword(String email, String password);
    Admin findByEmail(String email);
}
