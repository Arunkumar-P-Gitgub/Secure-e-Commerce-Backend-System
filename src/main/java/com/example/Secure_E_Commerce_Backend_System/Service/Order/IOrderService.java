package com.example.Secure_E_Commerce_Backend_System.Service.Order;

import com.example.Secure_E_Commerce_Backend_System.DTO.OrderDto;
import com.example.Secure_E_Commerce_Backend_System.Model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);

    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
