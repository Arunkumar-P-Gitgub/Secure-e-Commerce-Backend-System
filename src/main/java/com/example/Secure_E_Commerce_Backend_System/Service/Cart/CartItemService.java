package com.example.Secure_E_Commerce_Backend_System.Service.Cart;

import com.example.Secure_E_Commerce_Backend_System.Exceptions.ResourceNotFoundException;
import com.example.Secure_E_Commerce_Backend_System.Model.Cart;
import com.example.Secure_E_Commerce_Backend_System.Model.CartItem;
import com.example.Secure_E_Commerce_Backend_System.Model.Product;
import com.example.Secure_E_Commerce_Backend_System.Repository.CartItemRepository;
import com.example.Secure_E_Commerce_Backend_System.Repository.CartRepository;
import com.example.Secure_E_Commerce_Backend_System.Service.Product.IProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class CartItemService implements ICartItemService {
    private final CartItemRepository cartItemRepository;
    private final IProductService productService;
    private final ICartService cartService;
    private final CartRepository cartRepository;

    @Override
    public void addItemToCart(Long cartId, Long productId, int quantity) {

        Cart cart = cartService.getCart(cartId);
        Product product = productService.getProductById(productId);

        CartItem cartItem = new CartItem();
        cartItem.setProduct(product);
        cartItem.setQuantity(quantity);
        cartItem.setUnitPrice(product.getPrice());
        cartItem.setTotalPrice();

        cart.addItem(cartItem);
        cart.updateTotalAmount();

        cartRepository.save(cart);
    }


    @Override
    @Transactional
    public void removeItemFromCart(Long cartId, Long itemId) {

        Cart cart = cartService.getCart(cartId);

        CartItem itemToRemove = cart.getCartItems()
                .stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Item not found"));

        cart.removeItem(itemToRemove);
    }

    @Override
    @Transactional
    public void updateItemQuantity(Long cartId, Long itemId, int quantity) {

        Cart cart = cartService.getCart(cartId);

        CartItem item = cart.getCartItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        item.setQuantity(quantity);
        item.setUnitPrice(item.getProduct().getPrice());
        item.setTotalPrice();

        cart.updateTotalAmount();
    }
}


