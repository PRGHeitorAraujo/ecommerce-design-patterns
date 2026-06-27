package com.portfolio.ecommerce.patterns.observer;

import com.portfolio.ecommerce.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotificationObserver implements OrderObserver {

    @Override
    public void onOrderStatusChanged(Order order) {
        log.info("[EMAIL] Notifying {} — Order #{} status: {}",
                order.getCustomer().getEmail(),
                order.getId(),
                order.getStatus());
    }
}
