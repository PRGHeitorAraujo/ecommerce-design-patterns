package com.portfolio.ecommerce.patterns.chain;

import com.portfolio.ecommerce.exception.BusinessException;
import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.OrderItem;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class StockValidationHandler extends OrderValidationHandler {

    @Override
    public void validate(Order order) {
        log.info("[CHAIN] Validating stock for {} item(s)...", order.getItems().size());
        for (OrderItem item : order.getItems()) {
            int available = item.getProduct().getStockQuantity();
            int requested = item.getQuantity();
            if (available < requested) {
                throw new BusinessException(String.format(
                        "Insufficient stock for '%s'. Available: %d, Requested: %d",
                        item.getProduct().getName(), available, requested));
            }
        }
        log.info("[CHAIN] Stock OK — passing to next handler");
        validateNext(order);
    }
}
