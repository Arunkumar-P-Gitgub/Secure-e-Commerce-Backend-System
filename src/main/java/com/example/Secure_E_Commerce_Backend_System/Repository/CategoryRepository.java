package com.example.Secure_E_Commerce_Backend_System.Repository;

import com.example.Secure_E_Commerce_Backend_System.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {


    Category findByName(String name);

    boolean existsByName(String name);
}
