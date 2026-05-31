public class BookingFacade {
    private final RoomService roomService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public BookingFacade(
            RoomService roomService,
            PaymentService paymentService,
            NotificationService notificationService
    ) {
        this.roomService = roomService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public BookingResult bookRoom(String customerId, String email, String roomType, double amount) {
        if (!roomService.isRoomAvailable(roomType)) {
            return new BookingResult(false, "Room is not available", null);
        }

        if (!paymentService.charge(customerId, amount)) {
            return new BookingResult(false, "Payment failed", null);
        }

        String reservationId = roomService.reserveRoom(roomType);
        notificationService.sendConfirmation(email, reservationId);
        return new BookingResult(true, "Booking completed", reservationId);
    }
}

