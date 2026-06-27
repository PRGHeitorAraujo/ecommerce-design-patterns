package com.portfolio.ecommerce.patterns.strategy.payment;

import com.portfolio.ecommerce.model.Order;
import java.math.BigDecimal;

// Strategy (GoF) — define a família de algoritmos de pagamento
public interface PaymentStrategy {
    void processPayment(Order order, BigDecimal amount);
    String getPaymentMethod();
}
