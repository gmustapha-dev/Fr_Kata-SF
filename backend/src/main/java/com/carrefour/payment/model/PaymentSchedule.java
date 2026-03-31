package com.carrefour.payment.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentSchedule(
        int installmentNumber,
        BigDecimal amount,
        LocalDate dueDate
) {}