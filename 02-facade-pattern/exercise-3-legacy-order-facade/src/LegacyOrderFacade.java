public class LegacyOrderFacade {
    private final LegacyOrderProcessor legacyOrderProcessor;

    public LegacyOrderFacade(LegacyOrderProcessor legacyOrderProcessor) {
        this.legacyOrderProcessor = legacyOrderProcessor;
    }

    public LegacyOrderResult placeOrder(
            String customerId,
            String itemCode,
            int quantity,
            String cardNumber,
            String address
    ) {
        boolean processed = legacyOrderProcessor.process(
                customerId,
                itemCode,
                quantity,
                cardNumber,
                address
        );

        if (processed) {
            return new LegacyOrderResult(true, "Order placed successfully");
        }

        return new LegacyOrderResult(false, "Order could not be processed");
    }
}

