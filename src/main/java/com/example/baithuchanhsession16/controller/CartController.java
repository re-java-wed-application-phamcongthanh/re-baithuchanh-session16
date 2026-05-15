package com.example.baithuchanhsession16.controller;

import com.example.baithuchanhsession16.dto.CartItemDTO;
import com.example.baithuchanhsession16.dto.OrderRequest;
import com.example.baithuchanhsession16.entity.Product;
import com.example.baithuchanhsession16.entity.User;
import com.example.baithuchanhsession16.service.CartService;
import com.example.baithuchanhsession16.service.OrderService;
import com.example.baithuchanhsession16.service.ProductService;
import com.example.baithuchanhsession16.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Map;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final ProductService productService;
    private final OrderService orderService;
    private final UserService userService; // We'll create a simple one or mock it

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        model.addAttribute("cart", cartService.getCart(session));
        return "client/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, @RequestParam(defaultValue = "1") int quantity, HttpSession session) {
        Product product = productService.findById(productId);
        if (product != null) {
            cartService.addToCart(session, product, quantity);
        }
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {
        cartService.removeFromCart(session, id);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        Map<Long, CartItemDTO> cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/";
        }
        model.addAttribute("orderRequest", new OrderRequest());
        return "client/checkout";
    }

    @PostMapping("/checkout")
    public String doCheckout(@ModelAttribute OrderRequest orderRequest, 
                             HttpSession session, 
                             RedirectAttributes redirectAttributes) {
        Map<Long, CartItemDTO> cart = cartService.getCart(session);
        try {
            // For simplicity, we get or create a dummy user
            User user = userService.getOrCreateGuestUser();
            orderService.checkout(orderRequest, cart.values(), user);
            cartService.clearCart(session);
            redirectAttributes.addFlashAttribute("message", "Order placed successfully!");
            return "redirect:/cart/success";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/success")
    public String success() {
        return "client/success";
    }
}
