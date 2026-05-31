public class ShippingService {
    public String ship(String userId, String productId, int quantity) {
        if (userId.equalsIgnoreCase("fail-shipping")) {
            return null;
        }

        System.out.printf("Shipping %d unit(s) of %s to %s%n", quantity, productId, userId);
        return "TRACK-" + productId + "-" + System.currentTimeMillis();
    }
}

