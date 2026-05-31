public class PaymentService {
    public boolean charge(String customerId, double amount) {
        System.out.printf("Charged %.2f to customer %s%n", amount, customerId);
        return amount > 0;
    }
}

