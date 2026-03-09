package com.shopflow.order.repository;

import com.shopflow.order.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Get all items belonging to a specific order
    List<OrderItem> findByOrderOrderId(String orderId);

    // Get all items for a given product name (useful for reporting)
    List<OrderItem> findByProductNameIgnoreCase(String productName);

    // Check if any order contains a specific product
    boolean existsByProductNameIgnoreCase(String productName);

    // Total quantity ordered for a product across all orders
    @Query("SELECT COALESCE(SUM(oi.quantity), 0) FROM OrderItem oi " +
           "WHERE LOWER(oi.productName) = LOWER(:productName)")
    Long totalQuantityOrderedForProduct(@Param("productName") String productName);

    // Delete all items for an order (used when deleting an order manually)
    void deleteByOrderOrderId(String orderId);
}