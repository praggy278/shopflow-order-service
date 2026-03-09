package com.shopflow.order.controller;

import com.shopflow.order.dto.OrderRequest;
import com.shopflow.order.dto.OrderResponse;
import com.shopflow.order.model.OrderStatus;
import com.shopflow.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    // Explicit constructor injection
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // POST /api/orders — Place a new order
    @PostMapping
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody OrderRequest request) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(orderService.createOrder(request));
    }

    // GET /api/orders — List all orders
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAll() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // GET /api/orders/{orderId} — Get one order by UUID
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOne(
            @PathVariable String orderId) {
        return ResponseEntity.ok(orderService.getOrder(orderId));
    }

    // GET /api/orders/customer/{phoneNumber} — All orders for a customer
    @GetMapping("/customer/{phoneNumber}")
    public ResponseEntity<List<OrderResponse>> getByCustomer(
            @PathVariable String phoneNumber) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(phoneNumber));
    }

    // PATCH /api/orders/{orderId}/status?status=SHIPPED — Update status
    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable String orderId,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, status));
    }

    // DELETE /api/orders/{orderId} — Delete an order
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable String orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}