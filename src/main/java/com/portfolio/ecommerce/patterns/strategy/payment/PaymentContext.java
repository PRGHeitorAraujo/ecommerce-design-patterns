package com.portfolio.ecommerce.patterns.strategy.payment;

import com.portfolio.ecommerce.model.Order;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Context do Strategy — escolhe a implementação correta em tempo de execução
@Component
public class PaymentContext {

    private final Map<String, PaymentStrategy> strategies;

    // Spring injeta automaticamente todas as implementações de PaymentStrategy
    public PaymentContext(List<PaymentStrategy> paymentStrategies) {
        this.strategies = paymentStrategies.stream()
                .collect(Collectors.toMap(PaymentStrategy::getPaymentMethod, Function.identity()));
    }

    public void executePayment(Order order, BigDecimal amount) {
        PaymentStrategy strategy = strategies.get(order.getPaymentMethod().name());
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment method: " + order.getPaymentMethod());
        }
        strategy.processPayment(order, amount);
    }
}
