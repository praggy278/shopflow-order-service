package com.shopflow.order.dto;

import java.math.BigDecimal;

public class OrderItemResponse {

    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;

    public OrderItemResponse() {}

    public OrderItemResponse(String productName, Integer quantity,
                              BigDecimal unitPrice, BigDecimal subtotal) {
        this.productName = productName;
        this.quantity    = quantity;
        this.unitPrice   = unitPrice;
        this.subtotal    = subtotal;
    }

    // Getters
    public String getProductName()  { return productName; }
    public Integer getQuantity()    { return quantity; }
    public BigDecimal getUnitPrice(){ return unitPrice; }
    public BigDecimal getSubtotal() { return subtotal; }

    // Setters
    public void setProductName(String productName)   { this.productName = productName; }
    public void setQuantity(Integer quantity)         { this.quantity = quantity; }
    public void setUnitPrice(BigDecimal unitPrice)   { this.unitPrice = unitPrice; }
    public void setSubtotal(BigDecimal subtotal)     { this.subtotal = subtotal; }

    // Builder
    public static OrderItemResponseBuilder builder() {
        return new OrderItemResponseBuilder();
    }

    public static class OrderItemResponseBuilder {
        private String productName;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal subtotal;

        public OrderItemResponseBuilder productName(String productName) {
            this.productName = productName; return this;
        }
        public OrderItemResponseBuilder quantity(Integer quantity) {
            this.quantity = quantity; return this;
        }
        public OrderItemResponseBuilder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = unitPrice; return this;
        }
        public OrderItemResponseBuilder subtotal(BigDecimal subtotal) {
            this.subtotal = subtotal; return this;
        }
        public OrderItemResponse build() {
            return new OrderItemResponse(productName, quantity, unitPrice, subtotal);
        }
    }
}