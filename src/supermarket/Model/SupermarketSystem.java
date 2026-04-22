package supermarket.Model;

import java.util.Scanner;

public class SupermarketSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product category: ");
        String category = sc.nextLine();

        System.out.print("Enter product ID: ");
        String id = sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter supplier: ");
        String supplier = sc.nextLine();

        System.out.print("Enter location: ");
        String location = sc.nextLine();
        InventoryManager product = ProductFactory.createProduct(
                category, id, name, price, qty, supplier, location);

        if (product == null) {
            System.out.println("Invalid category!");
            return;
        }

        System.out.print("Enter customer name: ");
        String cname = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        Customer customer = new Customer("C1", cname, phone);

        System.out.print("Enter quantity to buy: ");
        int buyQty = sc.nextInt();

        product.processSale(buyQty);

        Order order = new Order("O1", product, buyQty);

        System.out.println("\n--- OUTPUT ---");
        System.out.println(product);
        System.out.println(customer);
        System.out.println(order);
    }
}
