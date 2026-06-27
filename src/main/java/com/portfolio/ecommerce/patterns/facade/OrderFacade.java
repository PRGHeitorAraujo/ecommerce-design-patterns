package com.portfolio.ecommerce.patterns.facade;

import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.enums.OrderStatus;
import com.portfolio.ecommerce.patterns.chain.CustomerValidationHandler;
import com.portfolio.ecommerce.patterns.chain.OrderValidationHandler;
import com.portfolio.ecommerce.patterns.chain.PaymentValidationHandler;
import com.portfolio.ecommerce.patterns.chain.StockValidationHandler;
import com.portfolio.ecommerce.patterns.observer.OrderEventPublisher;
import com.portfolio.ecommerce.patterns.strategy.discount.DiscountContext;
import com.portfolio.ecommerce.patterns.strategy.payment.PaymentContext;
import com.portfolio.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

// Facade (GoF) — simplifica o pipeline complexo de processamento de pedidos
// escondendo: validação (Chain), desconto (Strategy), pagamento (Strategy), notificação (Observer)
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderFacade {

    private final PaymentContext paymentContext;
    private final DiscountContext discountContext;
    private final OrderEventPublisher eventPublisher;
    private final OrderRepository orderRepository;

    public Order processOrder(Order order) {
        log.info("[FACADE] Starting pipeline for order #{}...", order.getId());

        // 1. Chain of Responsibility — valida cliente, estoque e pagamento em sequência
        buildValidationChain().validate(order);
        updateAndNotify(order, OrderStatus.VALIDATED);

        // 2. Strategy (Discount) — calcula desconto conforme método de pagamento ou cupom
        BigDecimal discount = discountContext.applyDiscount(
                order.getTotalAmount(), order.getPaymentMethod(), order.getCouponCode());
        order.setDiscountAmount(discount);

        // 3. Strategy (Payment) — processa pagamento com a implementação correta
        paymentContext.executePayment(order, order.getFinalAmount());
        updateAndNotify(order, OrderStatus.PAYMENT_PROCESSED);

        // 4. Observer — confirma pedido e notifica todos os observadores (email, estoque)
        Order confirmed = updateAndNotify(order, OrderStatus.CONFIRMED);

        log.info("[FACADE] Order #{} done. Total: R$ {} | Discount: R$ {} | Final: R$ {}",
                confirmed.getId(), confirmed.getTotalAmount(),
                confirmed.getDiscountAmount(), confirmed.getFinalAmount());
        return confirmed;
    }

    private OrderValidationHandler buildValidationChain() {
        OrderValidationHandler customer = new CustomerValidationHandler();
        OrderValidationHandler stock = new StockValidationHandler();
        OrderValidationHandler payment = new PaymentValidationHandler();
        customer.setNext(stock).setNext(payment);
        return customer;
    }

    private Order updateAndNotify(Order order, OrderStatus status) {
        order.setStatus(status);
        Order saved = orderRepository.save(order);
        eventPublisher.notifyStatusChanged(saved);
        return saved;
    }
}
