public class NotificationService {
    public void sendConfirmation(String email, String reservationId) {
        System.out.printf("Confirmation sent to %s for %s%n", email, reservationId);
    }
}

