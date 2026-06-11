package com.example.Secure_E_Commerce_Backend_System.Repository;

import com.example.Secure_E_Commerce_Backend_System.Model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
}
