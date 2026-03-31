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
public class FourInstallmentsStrategy implements PaymentStrategy {

    @Override
    public PaymentOption getType() {
        return PaymentOption.FOUR_INSTALLMENTS;
    }

    @Override
    public PaymentPlanResponse calculate(BigDecimal amount) {

        var total = amount.multiply(BigDecimal.valueOf(1.05));
        var installment = total.divide(BigDecimal.valueOf(4), 2, RoundingMode.HALF_UP);

        var schedule = IntStream.rangeClosed(1, 4)
                .mapToObj(i -> new PaymentSchedule(
                        i,
                        installment,
                        LocalDate.now().plusMonths(i - 1)
                ))
                .toList();

        return new PaymentPlanResponse(
                PaymentOption.FOUR_INSTALLMENTS,
                total,
                schedule
        );
    }
}