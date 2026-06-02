public class CustomerSummary {
    private final double total;
    private final String message;

    public CustomerSummary(double total, String message) {
        this.total = total;
        this.message = message;
    }

    public double getTotal() {
        return total;
    }

    public String getMessage() {
        return message;
    }
}

