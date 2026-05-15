package com.example.baithuchanhsession16.repository;

import com.example.baithuchanhsession16.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    @Query("SELECT SUM(o.totalPrice) FROM Order o WHERE o.status = 'DELIVERED' OR o.status = 'PENDING'")
    BigDecimal calculateTotalRevenue();

    @Query(value = "SELECT p.name as name, SUM(od.quantity) as totalQuantity " +
           "FROM order_details od " +
           "JOIN products p ON od.product_id = p.id " +
           "GROUP BY p.id, p.name " +
           "ORDER BY totalQuantity DESC " +
           "LIMIT 5", nativeQuery = true)
    List<Map<String, Object>> findTop5BestSellingProducts();
}
