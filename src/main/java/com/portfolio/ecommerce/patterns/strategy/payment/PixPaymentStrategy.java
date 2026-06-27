package com.portfolio.ecommerce.patterns.strategy.payment;

import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class PixPaymentStrategy implements PaymentStrategy {

    @Override
    public void processPayment(Order order, BigDecimal amount) {
        log.info("[PIX] Generating QR Code for order #{} — Amount: R$ {}", order.getId(), amount);
        log.info("[PIX] Payment confirmed instantly. 5% discount already applied.");
    }

    @Override
    public String getPaymentMethod() {
        return "PIX";
    }
}
