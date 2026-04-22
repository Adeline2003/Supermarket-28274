package supermarket.Model;

public class Customer {
    private String customerId;
    private String name;
    private String phone;

    public Customer() {}

    public Customer(String id, String name, String phone) {
        this.customerId = id;
        this.name = name;
        this.phone = phone;
    }

    // Getters & Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String id) { this.customerId = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String toString() {
        return "Customer: " + name + " (" + phone + ")";
    }
}
