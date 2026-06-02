public class CheckoutFacade {
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final EmailService emailService;
    private final TaxCalculator taxCalculator;
    private final Logger logger;

    public CheckoutFacade(
            InventoryService inventoryService,
            PaymentService paymentService,
            ShippingService shippingService,
            EmailService emailService,
            TaxCalculator taxCalculator,
            Logger logger
    ) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.shippingService = shippingService;
        this.emailService = emailService;
        this.taxCalculator = taxCalculator;
        this.logger = logger;
    }

    public OrderResult checkout(
            String userId,
            String state,
            String productId,
            int quantity,
            double unitPrice
    ) {
        if (!inventoryService.hasStock(productId, quantity)) {
            return fail(userId, "Product is out of stock");
        }

        double subtotal = unitPrice * quantity;
        double tax = taxCalculator.calculateTax(state, subtotal);
        double total = subtotal + tax;

        String paymentId = paymentService.charge(userId, total);
        if (paymentId == null) {
            return fail(userId, "Payment failed");
        }

        String reservationId = inventoryService.reserve(productId, quantity);
        String trackingNumber = shippingService.ship(userId, productId, quantity);

        if (trackingNumber == null) {
            paymentService.refund(paymentId);
            inventoryService.release(reservationId);
            return fail(userId, "Shipping failed");
        }

        emailService.sendReceipt(userId, total, trackingNumber);
        logger.logCheckoutAttempt(userId, true);
        return OrderResult.success("Checkout successful", trackingNumber);
    }

    private OrderResult fail(String userId, String message) {
        logger.logCheckoutAttempt(userId, false);
        return OrderResult.failure(message);
    }
}

