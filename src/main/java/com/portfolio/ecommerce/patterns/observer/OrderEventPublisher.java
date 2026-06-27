package com.portfolio.ecommerce.patterns.observer;

import com.portfolio.ecommerce.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

// Subject/Publisher do padrão Observer — notifica todos os observadores registrados
@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final List<OrderObserver> observers;

    public void notifyStatusChanged(Order order) {
        observers.forEach(observer -> observer.onOrderStatusChanged(order));
    }
}
