package com.portfolio.ecommerce.patterns.chain;

import com.portfolio.ecommerce.model.Order;

// Chain of Responsibility (GoF) — elo abstrato da cadeia de validação
public abstract class OrderValidationHandler {

    protected OrderValidationHandler next;

    public OrderValidationHandler setNext(OrderValidationHandler next) {
        this.next = next;
        return next;
    }

    public abstract void validate(Order order);

    protected void validateNext(Order order) {
        if (next != null) {
            next.validate(order);
        }
    }
}
