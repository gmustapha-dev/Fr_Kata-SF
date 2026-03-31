package com.carrefour.payment.service.strategy;

import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.model.PaymentOption;
import com.carrefour.payment.model.PaymentSchedule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class BankTransferStrategy implements PaymentStrategy {

    @Override
    public PaymentOption getType() {
        return PaymentOption.BANK_TRANSFER;
    }

    @Override
    public PaymentPlanResponse calculate(BigDecimal amount) {

        var total = amount.add(BigDecimal.ONE);

        return new PaymentPlanResponse(
                PaymentOption.BANK_TRANSFER,
                total,
                List.of(new PaymentSchedule(1, total, LocalDate.now()))
        );
    }
}
