package com.portfolio.ecommerce.patterns.observer;

import com.portfolio.ecommerce.model.Order;

// Observer (GoF) — contrato para quem quer ser notificado de mudanças no pedido
public interface OrderObserver {
    void onOrderStatusChanged(Order order);
}
