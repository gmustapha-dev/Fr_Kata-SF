package com.carrefour.payment.api;

import com.carrefour.payment.api.dto.PaymentPlanResponse;
import com.carrefour.payment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @GetMapping
    public List<PaymentPlanResponse> getPlans(@RequestParam BigDecimal amount) {
        return service.getPlans(amount);
    }
}
