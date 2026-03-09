package com.shopflow.order.service;

import com.shopflow.order.client.CustomerClient;
import com.shopflow.order.dto.OrderItemResponse;
import com.shopflow.order.dto.OrderRequest;
import com.shopflow.order.dto.OrderResponse;
import com.shopflow.order.model.Order;
import com.shopflow.order.model.OrderItem;
import com.shopflow.order.model.OrderStatus;
import com.shopflow.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;

    // Explicit constructor injection — no Lombok needed
    public OrderService(OrderRepository orderRepository, CustomerClient customerClient) {
        this.orderRepository = orderRepository;
        this.customerClient  = customerClient;
    }

    // ── CREATE ────────────────────────────────────────────────────────────
    public OrderResponse createOrder(OrderRequest request) {

        // Step 1: Validate customer exists via customer-service
        if (!customerClient.customerExists(request.getCustomerPhone())) {
            throw new RuntimeException(
                "No customer found with phone: " + request.getCustomerPhone() +
                ". Please register the customer first."
            );
        }

        // Step 2: Build Order entity (orderId + status set in @PrePersist)
        Order order = new Order();
        order.setCustomerPhone(request.getCustomerPhone());
        order.setShippingAddress(request.getShippingAddress());

        // Step 3: Build OrderItem list and compute total
        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (var itemReq : request.getItems()) {
            OrderItem item = new OrderItem();
            item.setProductName(itemReq.getProductName());
            item.setQuantity(itemReq.getQuantity());
            item.setUnitPrice(itemReq.getUnitPrice());
            item.setOrder(order);                        // set back-reference

            BigDecimal subtotal = itemReq.getUnitPrice()
                .multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            total = total.add(subtotal);

            items.add(item);
        }

        order.setItems(items);
        order.setTotalAmount(total);

        // Step 4: Save and return response
        return toResponse(orderRepository.save(order));
    }

    // ── READ ALL ──────────────────────────────────────────────────────────
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    // ── READ ONE by orderId ───────────────────────────────────────────────
    public OrderResponse getOrder(String orderId) {
        return toResponse(findOrThrow(orderId));
    }

    // ── READ ALL orders for a customer ────────────────────────────────────
    public List<OrderResponse> getOrdersByCustomer(String phoneNumber) {
        return orderRepository
            .findByCustomerPhoneOrderByCreatedAtDesc(phoneNumber)
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    // ── UPDATE status ─────────────────────────────────────────────────────
    public OrderResponse updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = findOrThrow(orderId);
        order.setStatus(newStatus);
        return toResponse(orderRepository.save(order));
    }

    // ── DELETE ────────────────────────────────────────────────────────────
    public void deleteOrder(String orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new RuntimeException("Order not found: " + orderId);
        }
        orderRepository.deleteById(orderId);
    }

    // ── Helpers ───────────────────────────────────────────────────────────
    private Order findOrThrow(String orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
    }

    private OrderResponse toResponse(Order o) {
        List<OrderItemResponse> itemResponses = o.getItems()
            .stream()
            .map(item -> OrderItemResponse.builder()
                .productName(item.getProductName())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity())))
                .build())
            .collect(Collectors.toList());

        return OrderResponse.builder()
            .orderId(o.getOrderId())
            .customerPhone(o.getCustomerPhone())
            .items(itemResponses)
            .totalAmount(o.getTotalAmount())
            .status(o.getStatus())
            .shippingAddress(o.getShippingAddress())
            .createdAt(o.getCreatedAt())
            .updatedAt(o.getUpdatedAt())
            .build();
    }
}