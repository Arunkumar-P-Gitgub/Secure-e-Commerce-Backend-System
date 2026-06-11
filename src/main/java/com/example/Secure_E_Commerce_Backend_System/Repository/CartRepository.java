package com.example.Secure_E_Commerce_Backend_System.Repository;

import com.example.Secure_E_Commerce_Backend_System.Model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Cart  findByUserId(Long userId);
}
