export type PaymentSchedule = {
    installmentNumber: number;
    amount: number;
    dueDate: string;
};

export type PaymentPlan = {
    option: string;
    totalAmount: number;
    schedule: PaymentSchedule[];
};