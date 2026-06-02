public class Customer {
    private final String name;
    private final String address;
    private final CustomerType type;
    private final String email;
    private final boolean vip;

    public Customer(String name, String address, CustomerType type, String email, boolean vip) {
        this.name = name;
        this.address = address;
        this.type = type;
        this.email = email;
        this.vip = vip;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public CustomerType getType() {
        return type;
    }

    public String getEmail() {
        return email;
    }

    public boolean isVip() {
        return vip;
    }
}

