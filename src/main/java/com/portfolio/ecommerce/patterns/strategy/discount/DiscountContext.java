package com.portfolio.ecommerce.patterns.strategy.discount;

import com.portfolio.ecommerce.model.enums.PaymentMethod;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Slf4j
@Component
public class DiscountContext {

    private static final BigDecimal PIX_DISCOUNT_PERCENT = new BigDecimal("5");

    public BigDecimal applyDiscount(BigDecimal amount, PaymentMethod paymentMethod, String couponCode) {
        DiscountStrategy strategy = resolveStrategy(paymentMethod, couponCode);
        BigDecimal discount = strategy.calculateDiscount(amount);
        log.info("[DISCOUNT] Strategy: {} — Discount: R$ {}", strategy.getDescription(), discount);
        return discount;
    }

    private DiscountStrategy resolveStrategy(PaymentMethod paymentMethod, String couponCode) {
        if (couponCode != null && !couponCode.isBlank()) {
            return switch (couponCode.toUpperCase()) {
                case "PROMO10" -> new CouponDiscountStrategy("PROMO10", new BigDecimal("10.00"));
                case "PROMO20" -> new CouponDiscountStrategy("PROMO20", new BigDecimal("20.00"));
                case "PROMO50" -> new CouponDiscountStrategy("PROMO50", new BigDecimal("50.00"));
                default -> new NoDiscountStrategy();
            };
        }
        if (PaymentMethod.PIX == paymentMethod) {
            return new PercentageDiscountStrategy(PIX_DISCOUNT_PERCENT);
        }
        return new NoDiscountStrategy();
    }
}
