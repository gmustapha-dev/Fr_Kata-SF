package com.carrefour.payment.service.strategy;

import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.model.PaymentOption;

import java.math.BigDecimal;

public interface PaymentStrategy {
    PaymentOption getType();
    PaymentPlanResponse calculate(BigDecimal amount);
}