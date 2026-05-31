import java.time.LocalDateTime;

public class Logger {
    public void logCheckoutAttempt(String userId, boolean success) {
        System.out.printf(
                "%s checkout attempt for %s: %s%n",
                LocalDateTime.now(),
                userId,
                success ? "success" : "fail"
        );
    }
}

