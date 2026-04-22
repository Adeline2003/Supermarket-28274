package supermarket.Model;

import supermarket.Service.Sellable;

public class InventoryManager extends Product implements Sellable {
    private String supplierName;
    private String storageLocation;

    public InventoryManager() {}

    public InventoryManager(String id, String name, double price, int qty, String category,
                            String supplierName, String storageLocation) {
        super(id, name, price, qty, category);
        this.supplierName = supplierName;
        this.storageLocation = storageLocation;
    }

    // Getters & Setters
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }

    // Implement abstract methods
    public double calculateDiscount() { return getPrice() * 0.1; }

    public double applyTax() { return getPrice() * 0.18; }

    public boolean checkAvailability() { return getQuantity() > 0; }

    public double calculateTotalValue() { return getPrice() * getQuantity(); }

    public void updateStock(int qty) { setQuantity(getQuantity() + qty); }

    public boolean validateProduct() { return getPrice() > 0 && getQuantity() >= 0; }

    public void generateReport() {
        System.out.println("Product Report: " + toString());
    }

    public String getCategoryDescription() {
        return "General Inventory Product";
    }

    // Interface methods
    public void processSale(int quantity) {
        if (quantity <= getQuantity()) {
            setQuantity(getQuantity() - quantity);
            System.out.println("Sale processed.");
        } else {
            System.out.println("Not enough stock!");
        }
    }

    public double calculateFinalPrice(int quantity) {
        return (getPrice() * quantity) - calculateDiscount() + applyTax();
    }

    public void printReceipt() {
        System.out.println("Receipt printed for " + getProductName());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Supplier: " + supplierName +
                ", Location: " + storageLocation;
    }
}
