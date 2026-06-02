public class Main {
    public static void main(String[] args) {
        LegacyOrderFacade facade = new LegacyOrderFacade(new LegacyOrderProcessor());

        LegacyOrderResult result = facade.placeOrder(
                "C100",
                "PHONE",
                2,
                "4242424242424242",
                "10 University Road"
        );

        System.out.println(result.getMessage());
    }
}

