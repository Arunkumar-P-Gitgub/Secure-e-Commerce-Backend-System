package com.example.Secure_E_Commerce_Backend_System.Repository;

import com.example.Secure_E_Commerce_Backend_System.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);

     User findAllByEmail(String email);
}
