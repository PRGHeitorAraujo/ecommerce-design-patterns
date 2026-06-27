package com.portfolio.ecommerce.patterns.strategy.discount;

import java.math.BigDecimal;

// Strategy (GoF) — define a família de algoritmos de desconto
public interface DiscountStrategy {
    BigDecimal calculateDiscount(BigDecimal originalAmount);
    String getDescription();
}
