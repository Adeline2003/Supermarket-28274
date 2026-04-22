package supermarket.Model;

public class ProductFactory {
    public static InventoryManager createProduct(String category, String id, String name,
                                                 double price, int qty,
                                                 String supplier, String location) {

        switch (category.toLowerCase()) {
            case "food":
                return new FoodProduct(id, name, price, qty, supplier, location, "2026-12-31");
            case "electronic":
                return new ElectronicProduct(id, name, price, qty, supplier, location, "2 years");
            case "beverage":
                return new BeverageProduct(id, name, price, qty, supplier,name, location, "500ml");
            default:
                return null;
        }
    }
}
