package com.portfolio.ecommerce.patterns.builder;

import com.portfolio.ecommerce.model.Customer;
import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.OrderItem;
import com.portfolio.ecommerce.model.enums.OrderStatus;
import com.portfolio.ecommerce.model.enums.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Builder (GoF) — constrói um Order complexo de forma fluente e legível
public class OrderBuilder {

    private Customer customer;
    private PaymentMethod paymentMethod;
    private String couponCode;
    private final List<OrderItem> items = new ArrayList<>();

    public static OrderBuilder newOrder() {
        return new OrderBuilder();
    }

    public OrderBuilder forCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public OrderBuilder withPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    public OrderBuilder withCoupon(String couponCode) {
        this.couponCode = couponCode;
        return this;
    }

    public OrderBuilder addItem(OrderItem item) {
        this.items.add(item);
        return this;
    }

    public Order build() {
        BigDecimal total = items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customer(customer)
                .paymentMethod(paymentMethod)
                .couponCode(couponCode)
                .items(items)
                .totalAmount(total)
                .discountAmount(BigDecimal.ZERO)
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        items.forEach(item -> item.setOrder(order));
        return order;
    }
}
