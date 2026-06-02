public class Main {
    public static void main(String[] args) {
        BookingFacade bookingFacade = new BookingFacade(
                new RoomService(),
                new PaymentService(),
                new NotificationService()
        );

        BookingResult result = bookingFacade.bookRoom(
                "C001",
                "ada@example.com",
                "standard",
                45000
        );

        System.out.println(result.getMessage());
        System.out.println("Reservation: " + result.getReservationId());
    }
}

