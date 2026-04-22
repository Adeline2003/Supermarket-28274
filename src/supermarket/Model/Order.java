package supermarket.Model;

public class Order {
    private String orderId;
    private Product product;
    private  int quantity;
    private double totalPrice;

    public Order(String orderId, Product product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        calculateTotalPrice();
    }

    public void calculateTotalPrice() {
        totalPrice = product.getPrice() * quantity;
    }

    public String toString() {
        return "Order ID: " + orderId +
                ", Product: " + product.getProductName() +
                ", Qty: " + quantity +
                ", Total: " + totalPrice;
    }
}
