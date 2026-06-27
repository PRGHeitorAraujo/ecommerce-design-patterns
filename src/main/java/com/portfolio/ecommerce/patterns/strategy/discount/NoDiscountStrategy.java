package com.portfolio.ecommerce.patterns.strategy.discount;

import java.math.BigDecimal;

public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public BigDecimal calculateDiscount(BigDecimal originalAmount) {
        return BigDecimal.ZERO;
    }

    @Override
    public String getDescription() {
        return "No discount applied";
    }
}
