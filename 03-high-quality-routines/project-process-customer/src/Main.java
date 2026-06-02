public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer(
                "Ada",
                "Lagos",
                CustomerType.PREMIUM,
                "ada@example.com",
                true
        );

        double[] orders = {5000, 2500, 1500};
        CustomerRefactored processor = new CustomerRefactored();
        CustomerSummary summary = processor.processCustomer(customer, orders, orders.length);

        System.out.println("Returned total: " + summary.getTotal());
    }
}

