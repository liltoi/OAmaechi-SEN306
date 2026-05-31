public class OrderResult {
    private final boolean success;
    private final String message;
    private final String trackingNumber;

    private OrderResult(boolean success, String message, String trackingNumber) {
        this.success = success;
        this.message = message;
        this.trackingNumber = trackingNumber;
    }

    public static OrderResult success(String message, String trackingNumber) {
        return new OrderResult(true, message, trackingNumber);
    }

    public static OrderResult failure(String message) {
        return new OrderResult(false, message, null);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }
}

