import { useState } from "react";
import PaymentForm from "./components/PaymentForm";
import PaymentResult from "./components/PaymentResult";
import { fetchPaymentPlans } from "./services/api";
import type { PaymentPlan } from "./types/payment";

function App() {
  const [data, setData] = useState<PaymentPlan[] | null>(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (amount: number) => {
    try {
      setLoading(true);
      const result = await fetchPaymentPlans(amount);
      setData(result);
    } catch (error) {
      alert("Error fetching data");
    } finally {
      setLoading(false);
    }
  };

  return (
      <div className="container">
        <PaymentForm onSubmit={handleSubmit} loading={loading} />
        <PaymentResult data={data} />
      </div>
  );
}

export default App;