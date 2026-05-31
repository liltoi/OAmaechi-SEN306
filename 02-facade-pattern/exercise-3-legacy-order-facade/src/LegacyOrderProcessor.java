public class LegacyOrderProcessor {
    public boolean process(
            String customerId,
            String itemCode,
            int quantity,
            String cardNumber,
            String address
    ) {
        System.out.println("Checking legacy stock system...");
        if (quantity <= 0 || quantity > 5) {
            return false;
        }

        System.out.println("Charging card through legacy payment gateway...");
        if (cardNumber == null || cardNumber.length() < 12) {
            return false;
        }

        System.out.println("Creating legacy shipment...");
        if (address == null || address.isBlank()) {
            return false;
        }

        System.out.println("Legacy order completed for " + customerId);
        return true;
    }
}

