import { useState } from "react";

type Props = {
    onSubmit: (amount: number) => void;
    loading: boolean;
};

export default function PaymentForm({ onSubmit, loading }: Props) {
    const [amount, setAmount] = useState<string>("");

    const handleSubmit = (e: React.FormEvent) => {
        e.preventDefault();
        if (!amount) return;
        onSubmit(Number(amount));
    };

    return (
        <form onSubmit={handleSubmit} className="card">
            <h2>Payment Calculator</h2>

            <input
                type="number"
                placeholder="Enter amount (€)"
                value={amount}
                onChange={(e) => setAmount(e.target.value)}
            />

            <button type="submit" disabled={loading}>
                {loading ? "Calculating..." : "Calculate"}
            </button>
        </form>
    );
}