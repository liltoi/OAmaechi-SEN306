public class EmailService {
    public void sendReceipt(String userId, double total, String trackingNumber) {
        System.out.printf(
                "Email sent to %s. Total paid: %.2f. Tracking: %s%n",
                userId,
                total,
                trackingNumber
        );
    }
}

