package supermarket.Model;

public class PersonalCareProduct extends InventoryManager{
    private String skinType;

    public PersonalCareProduct(String id, String name, double price, int qty,
                               String supplier, String location, String skinType) {
        super(id, name, price, qty, "Personal Care", supplier, location);
        this.skinType = skinType;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.18;
    }

    @Override
    public boolean checkAvailability() {
        return getQuantity() > 2;
    }

    @Override
    public String getCategoryDescription() {
        return "Personal hygiene product";
    }

    @Override
    public String toString() {
        return super.toString() + ", Skin Type: " + skinType;
    }
}
