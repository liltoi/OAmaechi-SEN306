public class CustomerRefactored {
    public CustomerSummary processCustomer(Customer customer, double[] orders, int orderCount) {
        validateCustomer(customer);
        validateOrders(orders, orderCount);

        double subtotal = orderTotal(orders, orderCount);
        double total = totalAfterDiscount(subtotal, discountRate(customer));
        String message = buildCustomerMessage(customer, total);

        printMessage(message);
        sendEmail(customer.getEmail(), message);

        return new CustomerSummary(total, message);
    }

    private void validateCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer is required");
        }
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }
        if (customer.getAddress() == null || customer.getAddress().isBlank()) {
            throw new IllegalArgumentException("Customer address is required");
        }
        if (customer.getType() == null) {
            throw new IllegalArgumentException("Customer type is required");
        }
    }

    private void validateOrders(double[] orders, int orderCount) {
        if (orders == null) {
            throw new IllegalArgumentException("Orders are required");
        }
        if (orderCount < 0 || orderCount > orders.length) {
            throw new IllegalArgumentException("Order count is invalid");
        }
        for (int i = 0; i < orderCount; i++) {
            if (orders[i] < 0) {
                throw new IllegalArgumentException("Orders cannot be negative");
            }
        }
    }

    private double orderTotal(double[] orders, int orderCount) {
        double total = 0;
        for (int i = 0; i < orderCount; i++) {
            total += orders[i];
        }
        return total;
    }

    private double discountRate(Customer customer) {
        return customer.getType().getDiscountRate();
    }

    private double totalAfterDiscount(double subtotal, double discountRate) {
        return subtotal - subtotal * discountRate;
    }

    private String buildCustomerMessage(Customer customer, double total) {
        String message = "Hello " + customer.getName()
                + " of " + customer.getAddress()
                + ", your total is " + total;

        if (customer.isVip()) {
            message += " (VIP)";
        }

        return message;
    }

    private void printMessage(String message) {
        System.out.println(message);
    }

    private void sendEmail(String email, String message) {
        if (email != null && !email.isBlank()) {
            System.out.println("Email sent to " + email + ": " + message);
        }
    }
}

