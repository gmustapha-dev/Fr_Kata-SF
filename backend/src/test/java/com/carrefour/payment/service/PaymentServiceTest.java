package com.carrefour.payment.service;


import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.config.PaymentProperties;
import com.carrefour.payment.model.PaymentOption;
import com.carrefour.payment.service.strategy.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

class PaymentServiceTest {

    private PaymentService service;

    @BeforeEach
    void setup() {

        var strategies = List.of(
                new ThreeInstallmentsStrategy(),
                new FourInstallmentsStrategy(),
                new BankTransferStrategy()
        );

        var factory = new PaymentStrategyFactory(strategies);

        var properties = new PaymentProperties();
        properties.setMinAmount(BigDecimal.valueOf(100));

        service = new PaymentService(factory, properties);
    }

    @Test
    @DisplayName("Given amount below threshold, when retrieving plans, then only bank transfer is returned")
    void should_return_only_bank_transfer_when_amount_below_threshold() {

        // given
        var amount = BigDecimal.valueOf(50);

        // when
        var result = service.getPlans(amount);

        // then
        assertThat(result)
                .hasSize(1)
                .first()
                .extracting(PaymentPlanResponse::option)
                .isEqualTo(PaymentOption.BANK_TRANSFER);
    }

    @Test
    @DisplayName("Given amount above threshold, when retrieving plans, then all payment options are returned")
    void should_return_all_payment_options_when_amount_above_threshold() {

        // given
        var amount = BigDecimal.valueOf(200);

        // when
        var result = service.getPlans(amount);

        // then
        assertThat(result)
                .extracting(PaymentPlanResponse::option)
                .containsExactlyInAnyOrder(
                        PaymentOption.BANK_TRANSFER,
                        PaymentOption.THREE_INSTALLMENTS,
                        PaymentOption.FOUR_INSTALLMENTS
                );
    }

    @Test
    @DisplayName("Given valid amount, when calculating four installments, then 5 percent fee is applied")
    void should_apply_5_percent_fee_for_four_installments() {

        // given
        var amount = BigDecimal.valueOf(200);

        // when
        var result = service.getPlans(amount);

        // then
        var fourPlan = result.stream()
                .filter(p -> p.option() == PaymentOption.FOUR_INSTALLMENTS)
                .findFirst()
                .orElseThrow();

        assertThat(fourPlan.totalAmount())
                .isEqualByComparingTo("210.00");
    }

    @Test
    @DisplayName("Given valid amount, when using bank transfer, then one euro fee is added")
    void should_add_one_euro_fee_for_bank_transfer() {

        // given
        var amount = BigDecimal.valueOf(200);

        // when
        var result = service.getPlans(amount);

        // then
        var bank = result.stream()
                .filter(p -> p.option() == PaymentOption.BANK_TRANSFER)
                .findFirst()
                .orElseThrow();

        assertThat(bank.totalAmount())
                .isEqualByComparingTo("201");
    }

    @Test
    @DisplayName("Given valid amount, when generating schedules, then correct number of installments is returned")
    void should_generate_correct_number_of_installments() {

        // given
        var amount = BigDecimal.valueOf(200);

        // when
        var result = service.getPlans(amount);

        // then
        var three = result.stream()
                .filter(p -> p.option() == PaymentOption.THREE_INSTALLMENTS)
                .findFirst()
                .orElseThrow();

        var four = result.stream()
                .filter(p -> p.option() == PaymentOption.FOUR_INSTALLMENTS)
                .findFirst()
                .orElseThrow();

        assertThat(three.schedule()).hasSize(3);
        assertThat(four.schedule()).hasSize(4);
    }
}