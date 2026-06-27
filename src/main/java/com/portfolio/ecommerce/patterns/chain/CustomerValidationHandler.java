package com.portfolio.ecommerce.patterns.chain;

import com.portfolio.ecommerce.exception.BusinessException;
import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CustomerValidationHandler extends OrderValidationHandler {

    @Override
    public void validate(Order order) {
        log.info("[CHAIN] Validating customer...");
        if (order.getCustomer() == null) {
            throw new BusinessException("Order must have a customer");
        }
        if (!order.getCustomer().isActive()) {
            throw new BusinessException("Customer " + order.getCustomer().getId() + " is inactive");
        }
        log.info("[CHAIN] Customer OK — passing to next handler");
        validateNext(order);
    }
}
