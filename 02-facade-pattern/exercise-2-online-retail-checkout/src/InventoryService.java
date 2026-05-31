public class InventoryService {
    public boolean hasStock(String productId, int quantity) {
        return quantity > 0 && quantity <= 10;
    }

    public String reserve(String productId, int quantity) {
        System.out.printf("Reserved %d unit(s) of %s%n", quantity, productId);
        return "RES-" + productId + "-" + quantity;
    }

    public void release(String reservationId) {
        System.out.println("Released inventory reservation: " + reservationId);
    }
}

