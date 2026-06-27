package com.portfolio.ecommerce.patterns.strategy.payment;

import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;

@Slf4j
@Component
public class BoletoPaymentStrategy implements PaymentStrategy {

    @Override
    public void processPayment(Order order, BigDecimal amount) {
        LocalDate dueDate = LocalDate.now().plusDays(7);
        log.info("[BOLETO] Generating boleto for order #{} — Amount: R$ {} — Due: {}",
                order.getId(), amount, dueDate);
    }

    @Override
    public String getPaymentMethod() {
        return "BOLETO";
    }
}
