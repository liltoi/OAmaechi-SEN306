public enum CustomerType {
    STANDARD(0.0),
    REGULAR(0.10),
    PREMIUM(0.20);

    private final double discountRate;

    CustomerType(double discountRate) {
        this.discountRate = discountRate;
    }

    public double getDiscountRate() {
        return discountRate;
    }
}

