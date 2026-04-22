package supermarket.Model;

public class ClothingProduct extends InventoryManager{
    private String size;

    public ClothingProduct(String id, String name, double price, int qty,
                           String supplier, String location, String size) {
        super(id, name, price, qty, "Clothing", supplier, location);
        this.size = size;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.25;
    }

    @Override
    public void updateStock(int qty) {
        setQuantity(getQuantity() + qty + 5); // bonus stock logic
    }

    @Override
    public String getCategoryDescription() {
        return "Wearable item";
    }

    @Override
    public String toString() {
        return super.toString() + ", Size: " + size;
    }
}
