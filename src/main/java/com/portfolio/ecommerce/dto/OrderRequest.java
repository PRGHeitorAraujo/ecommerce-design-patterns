package com.portfolio.ecommerce.dto;

import com.portfolio.ecommerce.model.enums.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record OrderRequest(
        @NotNull Long customerId,
        @NotNull PaymentMethod paymentMethod,
        String couponCode,
        @NotEmpty @Valid List<OrderItemRequest> items
) {}
