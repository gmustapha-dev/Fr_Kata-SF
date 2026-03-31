package com.carrefour.payment.service;

import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.config.PaymentProperties;
import com.carrefour.payment.model.PaymentOption;
import com.carrefour.payment.service.strategy.PaymentStrategyFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentStrategyFactory factory;
    private final PaymentProperties properties;

    public PaymentService(PaymentStrategyFactory factory, PaymentProperties properties) {
        this.factory = factory;
        this.properties = properties;
    }

    public List<PaymentPlanResponse> getPlans(BigDecimal amount) {

        var result = new ArrayList<PaymentPlanResponse>();

        result.add(factory.getStrategy(PaymentOption.BANK_TRANSFER).calculate(amount));

        if (amount.compareTo(properties.getMinAmount()) >= 0) {
            result.add(factory.getStrategy(PaymentOption.THREE_INSTALLMENTS).calculate(amount));
            result.add(factory.getStrategy(PaymentOption.FOUR_INSTALLMENTS).calculate(amount));
        }

        return result;
    }
}