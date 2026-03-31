import type { PaymentPlan } from "../types/payment";
const API_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api";

export const fetchPaymentPlans = async (amount: number): Promise<PaymentPlan[]> => {
    const response = await fetch(
        `${API_URL}/payments?amount=${amount}`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch payment plans");
    }

    return response.json();
};