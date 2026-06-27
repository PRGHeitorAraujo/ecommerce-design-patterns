package com.portfolio.ecommerce.patterns.chain;

import com.portfolio.ecommerce.exception.BusinessException;
import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;
import java.math.BigDecimal;

@Slf4j
public class PaymentValidationHandler extends OrderValidationHandler {

    @Override
    public void validate(Order order) {
        log.info("[CHAIN] Validating payment method and amount...");
        if (order.getPaymentMethod() == null) {
            throw new BusinessException("Payment method is required");
        }
        if (order.getTotalAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Order total must be greater than zero");
        }
        log.info("[CHAIN] Payment validation OK — chain complete");
        validateNext(order);
    }
}
