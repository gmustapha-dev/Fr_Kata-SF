package com.carrefour.payment.api.dto;

import com.carrefour.payment.model.PaymentOption;
import com.carrefour.payment.model.PaymentSchedule;

import java.math.BigDecimal;
import java.util.List;

public record PaymentPlanResponse(
        PaymentOption option,
        BigDecimal totalAmount,
        List<PaymentSchedule> schedule
) {}
