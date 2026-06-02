public class TaxCalculator {
    public double calculateTax(String state, double subtotal) {
        if ("CA".equalsIgnoreCase(state)) {
            return subtotal * 0.08;
        }
        return 0.0;
    }
}

