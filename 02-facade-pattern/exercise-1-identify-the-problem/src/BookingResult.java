public class BookingResult {
    private final boolean success;
    private final String message;
    private final String reservationId;

    public BookingResult(boolean success, String message, String reservationId) {
        this.success = success;
        this.message = message;
        this.reservationId = reservationId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getReservationId() {
        return reservationId;
    }
}

