package com.shopflow.order.dto;

import com.shopflow.order.model.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {

    private String orderId;
    private String customerPhone;
    private List<OrderItemResponse> items;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private String shippingAddress;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public OrderResponse() {}

    public OrderResponse(String orderId, String customerPhone,
                         List<OrderItemResponse> items, BigDecimal totalAmount,
                         OrderStatus status, String shippingAddress,
                         LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.orderId          = orderId;
        this.customerPhone    = customerPhone;
        this.items            = items;
        this.totalAmount      = totalAmount;
        this.status           = status;
        this.shippingAddress  = shippingAddress;
        this.createdAt        = createdAt;
        this.updatedAt        = updatedAt;
    }

    // Getters
    public String getOrderId()                  { return orderId; }
    public String getCustomerPhone()            { return customerPhone; }
    public List<OrderItemResponse> getItems()   { return items; }
    public BigDecimal getTotalAmount()          { return totalAmount; }
    public OrderStatus getStatus()              { return status; }
    public String getShippingAddress()          { return shippingAddress; }
    public LocalDateTime getCreatedAt()         { return createdAt; }
    public LocalDateTime getUpdatedAt()         { return updatedAt; }

    // Setters
    public void setOrderId(String orderId)                      { this.orderId = orderId; }
    public void setCustomerPhone(String customerPhone)          { this.customerPhone = customerPhone; }
    public void setItems(List<OrderItemResponse> items)         { this.items = items; }
    public void setTotalAmount(BigDecimal totalAmount)          { this.totalAmount = totalAmount; }
    public void setStatus(OrderStatus status)                   { this.status = status; }
    public void setShippingAddress(String shippingAddress)      { this.shippingAddress = shippingAddress; }
    public void setCreatedAt(LocalDateTime createdAt)           { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt)           { this.updatedAt = updatedAt; }

    // Builder
    public static OrderResponseBuilder builder() {
        return new OrderResponseBuilder();
    }

    public static class OrderResponseBuilder {
        private String orderId;
        private String customerPhone;
        private List<OrderItemResponse> items;
        private BigDecimal totalAmount;
        private OrderStatus status;
        private String shippingAddress;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public OrderResponseBuilder orderId(String orderId) {
            this.orderId = orderId; return this;
        }
        public OrderResponseBuilder customerPhone(String customerPhone) {
            this.customerPhone = customerPhone; return this;
        }
        public OrderResponseBuilder items(List<OrderItemResponse> items) {
            this.items = items; return this;
        }
        public OrderResponseBuilder totalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount; return this;
        }
        public OrderResponseBuilder status(OrderStatus status) {
            this.status = status; return this;
        }
        public OrderResponseBuilder shippingAddress(String shippingAddress) {
            this.shippingAddress = shippingAddress; return this;
        }
        public OrderResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt; return this;
        }
        public OrderResponseBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt; return this;
        }
        public OrderResponse build() {
            return new OrderResponse(orderId, customerPhone, items,
                    totalAmount, status, shippingAddress, createdAt, updatedAt);
        }
    }
}