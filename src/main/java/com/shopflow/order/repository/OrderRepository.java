package com.shopflow.order.repository;

import com.shopflow.order.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

    // All orders for a customer (one customer → many orders)
    List<Order> findByCustomerPhoneOrderByCreatedAtDesc(String customerPhone);

    // Orders by status
    List<Order> findByStatus(OrderStatus status);

    // Count orders per customer
    long countByCustomerPhone(String customerPhone);
}