package supermarket.Model;

public class ElectronicProduct extends InventoryManager{
    private String warranty;

    public ElectronicProduct(String id, String name, double price, int qty,
                             String supplier, String location, String warranty) {
        super(id, name, price, qty, "Electronic", supplier, location);
        this.warranty = warranty;
    }

    @Override
    public double applyTax() {
        return getPrice() * 0.25;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }

    @Override
    public String getCategoryDescription() {
        return "Electronic device";
    }

    @Override
    public String toString() {
        return super.toString() + ", Warranty: " + warranty;
    }
}
