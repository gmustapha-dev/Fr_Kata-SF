package com.carrefour.payment.service.strategy;

import com.carrefour.payment.model.PaymentOption;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PaymentStrategyFactory {

    private final Map<PaymentOption, PaymentStrategy> strategies;

    public PaymentStrategyFactory(List<PaymentStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        PaymentStrategy::getType,
                        s -> s
                ));
    }

    public PaymentStrategy getStrategy(PaymentOption option) {
        return strategies.get(option);
    }
}