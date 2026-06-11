package com.example.Secure_E_Commerce_Backend_System.Service.Cart;

import com.example.Secure_E_Commerce_Backend_System.Model.Cart;
import com.example.Secure_E_Commerce_Backend_System.Model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);

    Cart initializeNewCart(User user);

    Cart getCartByUserId(Long userId);

}
