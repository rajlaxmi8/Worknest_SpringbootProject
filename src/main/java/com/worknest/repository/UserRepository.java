package com.worknest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.worknest.model.User;
public interface UserRepository extends org.springframework.data.jpa.repository.JpaRepository<User, Long> {
    User findByEmail(String email);
}
