package com.portfolio.ecommerce.patterns.observer;

import com.portfolio.ecommerce.model.Order;
import com.portfolio.ecommerce.model.OrderItem;
import com.portfolio.ecommerce.model.enums.OrderStatus;
import com.portfolio.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockUpdateObserver implements OrderObserver {

    private final ProductRepository productRepository;

    @Override
    public void onOrderStatusChanged(Order order) {
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            return;
        }
        for (OrderItem item : order.getItems()) {
            int newStock = item.getProduct().getStockQuantity() - item.getQuantity();
            item.getProduct().setStockQuantity(newStock);
            productRepository.save(item.getProduct());
            log.info("[STOCK] '{}' — {} unit(s) deducted. Remaining: {}",
                    item.getProduct().getName(), item.getQuantity(), newStock);
        }
    }
}
