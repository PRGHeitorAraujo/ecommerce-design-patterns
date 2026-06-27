package com.portfolio.ecommerce.patterns.strategy.discount;

import java.math.BigDecimal;

public class CouponDiscountStrategy implements DiscountStrategy {

    private final String couponCode;
    private final BigDecimal fixedAmount;

    public CouponDiscountStrategy(String couponCode, BigDecimal fixedAmount) {
        this.couponCode = couponCode;
        this.fixedAmount = fixedAmount;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal originalAmount) {
        return fixedAmount.compareTo(originalAmount) > 0 ? originalAmount : fixedAmount;
    }

    @Override
    public String getDescription() {
        return "Coupon [" + couponCode + "] — R$ " + fixedAmount + " off";
    }
}
