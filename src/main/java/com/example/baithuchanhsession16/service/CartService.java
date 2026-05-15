package com.example.baithuchanhsession16.service;

import com.example.baithuchanhsession16.dto.CartItemDTO;
import com.example.baithuchanhsession16.entity.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class CartService {
    private static final String CART_SESSION_KEY = "SHOPPING_CART";

    @SuppressWarnings("unchecked")
    public Map<Long, CartItemDTO> getCart(HttpSession session) {
        Map<Long, CartItemDTO> cart = (Map<Long, CartItemDTO>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, Product product, int quantity) {
        Map<Long, CartItemDTO> cart = getCart(session);
        if (cart.containsKey(product.getId())) {
            CartItemDTO item = cart.get(product.getId());
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cart.put(product.getId(), CartItemDTO.builder()
                    .productId(product.getId())
                    .name(product.getName())
                    .price(product.getPrice())
                    .quantity(quantity)
                    .image(product.getImage())
                    .build());
        }
    }

    public void removeFromCart(HttpSession session, Long productId) {
        getCart(session).remove(productId);
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }
}
