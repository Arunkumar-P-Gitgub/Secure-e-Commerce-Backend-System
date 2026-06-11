package com.example.Secure_E_Commerce_Backend_System.Request;

import com.example.Secure_E_Commerce_Backend_System.Model.Category;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;


    private Category category;
}
