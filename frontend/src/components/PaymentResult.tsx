import type { PaymentPlan } from "../types/payment";

type Props = {
    data: PaymentPlan[] | null;
};

export default function PaymentResult({ data }: Props) {
    if (!data) return null;

    return (
        <div className="results">
            {data.map((plan, index) => (
                <div key={index} className="card">
                    <h3>{plan.option.replaceAll("_", " ")}</h3>
                    <p>
                        <strong>Total:</strong> {plan.totalAmount} €
                    </p>

                    <ul>
                        {plan.schedule.map((item) => (
                            <li key={item.installmentNumber}>
                                #{item.installmentNumber} → {item.amount} € ({item.dueDate})
                            </li>
                        ))}
                    </ul>
                </div>
            ))}
        </div>
    );
}