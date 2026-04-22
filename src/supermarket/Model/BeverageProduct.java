package supermarket.Model;

public class BeverageProduct extends  InventoryManager{
    private String expiryDate;

    public BeverageProduct(String id, String name, double price, int qty, String category, String supplierName, String storageLocation, String expiryDate) {
        super(id, name, price, qty, category, supplierName, storageLocation);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public double applyTax() {
        return getPrice()*0.5;
    }

    @Override
    public boolean validateProduct() {
        return super.validateProduct();

    }
}
