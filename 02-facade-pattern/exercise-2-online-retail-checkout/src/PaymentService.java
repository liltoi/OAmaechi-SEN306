public class PaymentService {
    public String charge(String userId, double amount) {
        if (amount <= 0 || userId.equalsIgnoreCase("fail-payment")) {
            return null;
        }

        System.out.printf("Charged %.2f to %s%n", amount, userId);
        return "PAY-" + userId + "-" + Math.round(amount);
    }

    public void refund(String paymentId) {
        System.out.println("Refunded payment: " + paymentId);
    }
}

