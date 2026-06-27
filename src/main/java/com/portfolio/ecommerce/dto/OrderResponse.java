package com.portfolio.ecommerce.dto;

import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.enums.OrderStatus;
import com.portfolio.ecommerce.model.enums.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        String customerName,
        List<ItemResponse> items,
        OrderStatus status,
        PaymentMethod paymentMethod,
        BigDecimal totalAmount,
        BigDecimal discountAmount,
        BigDecimal finalAmount,
        String couponCode,
        LocalDateTime createdAt
) {
    public record ItemResponse(String productName, Integer quantity, BigDecimal unitPrice, BigDecimal subtotal) {}

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomer().getName(),
                order.getItems().stream()
                        .map(i -> new ItemResponse(
                                i.getProduct().getName(),
                                i.getQuantity(),
                                i.getUnitPrice(),
                                i.getSubtotal()))
                        .toList(),
                order.getStatus(),
                order.getPaymentMethod(),
                order.getTotalAmount(),
                order.getDiscountAmount(),
                order.getFinalAmount(),
                order.getCouponCode(),
                order.getCreatedAt()
        );
    }
}
