import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// 1. Product Class (Encapsulation)
class Product {
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int quantity) {
        this.stock -= quantity;
    }
}

// 2. Main Application Class
public class InventoryBillingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // HashMap stores Product ID -> Product Object for O(1) fast search
        HashMap<String, Product> inventory = new HashMap<>();
        inventory.put("P101", new Product("USB Keyboard", 650.0, 20));
        inventory.put("P102", new Product("Wireless Mouse", 450.0, 15));
        inventory.put("P103", new Product("HDMI Cable", 250.0, 30));
        inventory.put("P104", new Product("Laptop Stand", 1200.0, 10));

        HashMap<String, Integer> cart = new HashMap<>();

        while (true) {
            System.out.println("\n1. View Inventory  2. Add to Cart  3. Generate Bill  4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Available Inventory ---");
                    System.out.printf("%-8s %-18s %-10s %-8s%n", "ID", "Name", "Price", "Stock");
                    for (Map.Entry<String, Product> entry : inventory.entrySet()) {
                        Product p = entry.getValue();
                        System.out.printf("%-8s %-18s Rs.%-7.2f %-8d%n",
                                entry.getKey(), p.getName(), p.getPrice(), p.getStock());
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID (e.g., P101): ");
                    String id = sc.next().toUpperCase();
                    if (!inventory.containsKey(id)) {
                        System.out.println("Product not found!");
                        break;
                    }
                    Product selected = inventory.get(id);
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    if (qty <= 0 || qty > selected.getStock()) {
                        System.out.println("Invalid or insufficient stock. Available: " + selected.getStock());
                        break;
                    }
                    cart.put(id, cart.getOrDefault(id, 0) + qty);
                    selected.reduceStock(qty);
                    System.out.println("Added " + qty + " x " + selected.getName() + " to cart.");
                    break;

                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty!");
                        break;
                    }
                    double subtotal = 0;
                    System.out.println("\n=========== TAX INVOICE ===========");
                    for (Map.Entry<String, Integer> item : cart.entrySet()) {
                        Product p = inventory.get(item.getKey());
                        int q = item.getValue();
                        double lineTotal = p.getPrice() * q;
                        subtotal += lineTotal;
                        System.out.printf("%-16s x%-3d = Rs.%.2f%n", p.getName(), q, lineTotal);
                    }
                    // Discount: 10% if subtotal >= 2000
                    double discount = (subtotal >= 2000) ? subtotal * 0.10 : 0;
                    double taxableAmount = subtotal - discount;
                    double gst = taxableAmount * 0.18; // 18% GST
                    double grandTotal = taxableAmount + gst;

                    System.out.println("-----------------------------------");
                    System.out.printf("Subtotal:              Rs.%.2f%n", subtotal);
                    System.out.printf("Discount (10%%):       -Rs.%.2f%n", discount);
                    System.out.printf("GST (18%%):            +Rs.%.2f%n", gst);
                    System.out.printf("Grand Total:           Rs.%.2f%n", grandTotal);
                    System.out.println("===================================");
                    cart.clear();
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}