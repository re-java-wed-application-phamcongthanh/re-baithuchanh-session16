package com.example.baithuchanhsession16.service;

import com.example.baithuchanhsession16.dto.CartItemDTO;
import com.example.baithuchanhsession16.dto.OrderRequest;
import com.example.baithuchanhsession16.entity.Order;
import com.example.baithuchanhsession16.entity.OrderDetail;
import com.example.baithuchanhsession16.entity.Product;
import com.example.baithuchanhsession16.entity.User;
import com.example.baithuchanhsession16.repository.OrderDetailRepository;
import com.example.baithuchanhsession16.repository.OrderRepository;
import com.example.baithuchanhsession16.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;

    @Transactional(rollbackFor = Exception.class)
    public void checkout(OrderRequest orderRequest, Collection<CartItemDTO> cartItems, User user) throws Exception {
        BigDecimal total = cartItems.stream()
                .map(CartItemDTO::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .user(user)
                .orderDate(LocalDateTime.now())
                .totalPrice(total)
                .status("PENDING")
                .receiverName(orderRequest.getReceiverName())
                .phone(orderRequest.getPhone())
                .address(orderRequest.getAddress())
                .build();

        orderRepository.save(order);

        for (CartItemDTO item : cartItems) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new Exception("Product not found: " + item.getName()));

            if (product.getStock() < item.getQuantity()) {
                throw new Exception("Product " + product.getName() + " does not have enough stock.");
            }

            // Update Stock
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            // Save Detail
            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .product(product)
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .build();
            orderDetailRepository.save(detail);
        }
    }

    public BigDecimal getTotalRevenue() {
        BigDecimal revenue = orderRepository.calculateTotalRevenue();
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    public List<Map<String, Object>> getTop5BestSellers() {
        return orderRepository.findTop5BestSellingProducts();
    }
}
