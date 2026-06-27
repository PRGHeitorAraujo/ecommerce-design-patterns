package com.portfolio.ecommerce.patterns.strategy.payment;

import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public void processPayment(Order order, BigDecimal amount) {
        log.info("[CREDIT CARD] Processing R$ {} for order #{} — sending to payment gateway",
                amount, order.getId());
        log.info("[CREDIT CARD] Authorization approved.");
    }

    @Override
    public String getPaymentMethod() {
        return "CREDIT_CARD";
    }
}
