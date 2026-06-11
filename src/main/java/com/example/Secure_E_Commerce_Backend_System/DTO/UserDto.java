package com.example.Secure_E_Commerce_Backend_System.DTO;

import com.example.Secure_E_Commerce_Backend_System.Model.Cart;
import lombok.Data;

import java.util.List;

@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private List<OrderDto> orders;
    private CartDto cart;
}
