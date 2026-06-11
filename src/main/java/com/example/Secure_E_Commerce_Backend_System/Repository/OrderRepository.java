package com.example.Secure_E_Commerce_Backend_System.Repository;

import com.example.Secure_E_Commerce_Backend_System.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
