package supermarket.Model;

public class CleaningProduct extends InventoryManager{
    private String chemicalType;

    public CleaningProduct(String id, String name, double price, int qty,
                           String supplier, String location, String chemicalType) {
        super(id, name, price, qty, "Cleaning", supplier, location);
        this.chemicalType = chemicalType;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct() && chemicalType != null;
    }

    @Override
    public double applyTax() {
        return getPrice() * 0.12;
    }

    @Override
    public String getCategoryDescription() {
        return "Cleaning agent";
    }

    @Override
    public String toString() {
        return super.toString() + ", Chemical Type: " + chemicalType;
    }
}
