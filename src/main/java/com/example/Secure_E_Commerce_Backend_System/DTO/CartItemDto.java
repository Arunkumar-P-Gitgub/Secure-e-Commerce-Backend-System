package com.example.Secure_E_Commerce_Backend_System.DTO;

import com.example.Secure_E_Commerce_Backend_System.Model.Product;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemDto {
    private Long itemId;
    private Integer quantity;
    private BigDecimal unitPrice;
    private ProductDto product;
}
