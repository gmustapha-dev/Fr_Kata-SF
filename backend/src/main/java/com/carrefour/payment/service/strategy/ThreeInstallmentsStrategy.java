package com.carrefour.payment.service.strategy;


import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.model.PaymentOption;
import com.carrefour.payment.model.PaymentSchedule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.stream.IntStream;

@Component
public class ThreeInstallmentsStrategy implements PaymentStrategy {

    @Override
    public PaymentOption getType() {
        return PaymentOption.THREE_INSTALLMENTS;
    }

    @Override
    public PaymentPlanResponse calculate(BigDecimal amount) {

        var installment = amount.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        var schedule = IntStream.rangeClosed(1, 3)
                .mapToObj(i -> new PaymentSchedule(
                        i,
                        installment,
                        LocalDate.now().plusMonths(i - 1)
                ))
                .toList();

        return new PaymentPlanResponse(
                PaymentOption.THREE_INSTALLMENTS,
                amount,
                schedule
        );
    }
}