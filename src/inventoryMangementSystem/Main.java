package inventoryMangementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        manager.loadFromFile();
        int choice = 0;

        while (choice != 9) {
            System.out.println("\n====== Inventory Menu ======");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Search Product");
            System.out.println("5. Sort By Name");
            System.out.println("6. Sort By Price");
            System.out.println("7. Sort By Quantity");
            System.out.println("8. Show All");
            System.out.println("9. Save and Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                Product p = new Product(id, name, price, qty);
                manager.addProduct(p);
            }

            else if (choice == 2) {
                System.out.print("Enter ID to edit: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("New Name: ");
                String newName = sc.nextLine();

                System.out.print("New Price: ");
                double newPrice = sc.nextDouble();

                System.out.print("New Quantity: ");
                int newQty = sc.nextInt();

                manager.editProduct(id, newName, newPrice, newQty);
            }

            else if (choice == 3) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                manager.deleteProduct(id);
            }

            else if (choice == 4) {
                sc.nextLine();
                System.out.print("Enter product name: ");
                String name = sc.nextLine();
                manager.searchProduct(name);
            }

            else if (choice == 5) {
                manager.sortByName();
            }

            else if (choice == 6) {
                manager.sortByPrice();
            }

            else if (choice == 7) {
                manager.sortByQuantity();
            }

            else if (choice == 8) {
                manager.showAll();
            }

            else if (choice == 9) {
                manager.saveToFile();
                System.out.println("Exiting...");
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
