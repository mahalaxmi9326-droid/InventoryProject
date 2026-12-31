import java.util.*;

class Item {
    String code;
    String name;
    double price;
    int quantity;

    Item(String code, String name, double price, int quantity) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return code + " | " + name + " | Rs." + price + " | Qty: " + quantity;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Item> inventory = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Sort by Name");
            System.out.println("4. Sort by Price");
            System.out.println("5. Sort by Quantity");
            System.out.println("6. Low Stock Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter item code: ");
                    String code = sc.nextLine();

                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    inventory.put(code,
                        new Item(code, name, price, quantity));

                    System.out.println("Item added successfully!");
                    break;

                case 2:
                    for (Item item : inventory.values()) {
                        System.out.println(item);
                    }
                    break;

                case 3:
                    inventory.values().stream()
                        .sorted(Comparator.comparing(i -> i.name))
                        .forEach(System.out::println);
                    break;

                case 4:
                    inventory.values().stream()
                        .sorted(Comparator.comparingDouble(i -> i.price))
                        .forEach(System.out::println);
                    break;

                case 5:
                    inventory.values().stream()
                        .sorted(Comparator.comparingInt(i -> i.quantity))
                        .forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("===== LOW STOCK REPORT =====");

                    for (Item item : inventory.values()) {
                        if (item.quantity < 5) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
