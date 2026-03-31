import type { PaymentPlan } from "../types/payment";

export const fetchPaymentPlans = async (amount: number): Promise<PaymentPlan[]> => {
    const response = await fetch(
        `http://localhost:8080/api/payments?amount=${amount}`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch payment plans");
    }

    return response.json();
};