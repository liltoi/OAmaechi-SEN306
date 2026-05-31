public class Main {
    public static void main(String[] args) {
        CheckoutFacade checkoutFacade = new CheckoutFacade(
                new InventoryService(),
                new PaymentService(),
                new ShippingService(),
                new EmailService(),
                new TaxCalculator(),
                new Logger()
        );

        OrderResult result = checkoutFacade.checkout("U100", "CA", "LAPTOP", 2, 500.0);

        System.out.println(result.getMessage());
        System.out.println("Tracking number: " + result.getTrackingNumber());
    }
}

