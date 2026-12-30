package com.diegogomez.app;

import com.diegogomez.model.Product;
import com.diegogomez.repository.CsvProductRepository;
import com.diegogomez.repository.ProductRepository;
import com.diegogomez.service.InventoryService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductRepository repository = new CsvProductRepository();
        InventoryService inventory = new InventoryService(repository);
        int option = 0;
        do {
            try {
                System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add product");
                System.out.println("2. List products");
                System.out.println("3. Search product by ID");
                System.out.println("4. Update stock");
                System.out.println("5. Delete product");
                System.out.println("6. Calculate inventory value");
                System.out.println("7. Show low-stock products");
                System.out.println("8. Search products by name");
                System.out.println("9. Sort products by price");
                System.out.println("10. Update product");
                System.out.println("11. Exit");
                System.out.print("Select an option: ");
                option = scanner.nextInt();
                switch (option) {
                    case 1: {
                        System.out.println("Enter product ID:");
                        int productId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter product name:");
                        String name = scanner.nextLine();
                        System.out.println("Enter product price:");
                        double price = scanner.nextDouble();
                        System.out.println("Enter product stock:");
                        int stock = scanner.nextInt();
                        Product product = new Product(productId, name, price, stock);
                        inventory.addProduct(product);
                        inventory.listProducts();
                        break;
                    }
                    case 2:
                        inventory.listProducts();
                        break;
                    case 3: {
                        System.out.println("Enter product ID:");
                        int productId = scanner.nextInt();
                        Product found = inventory.findProductById(productId);
                        if (found != null) {
                            System.out.println("Product found: " + found);
                        } else {
                            System.out.println("Product not found");
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("Enter product ID: ");
                        int productId = scanner.nextInt();
                        System.out.println("Enter new stock for the product: ");
                        int newStock = scanner.nextInt();
                        inventory.updateStock(productId, newStock);
                        break;
                    }
                    case 5: {
                        System.out.println("Enter product ID: ");
                        int productId = scanner.nextInt();
                        inventory.deleteProduct(productId);
                        System.out.println("List of updated products: ");
                        inventory.listProducts();
                        break;
                    }
                    case 6: {
                        double totalValue = inventory.calculateInventoryValue();
                        System.out.println("Total value: " + totalValue);
                        break;
                    }
                    case 7: {
                        System.out.println("Enter the minimum stock level: ");
                        int minStock = scanner.nextInt();
                        inventory.listLowStockProducts(minStock);
                        break;
                    }
                    case 8: {
                        scanner.nextLine();
                        System.out.println("Enter the name: ");
                        String name = scanner.nextLine();
                        inventory.searchProductsByName(name);
                        break;
                    }
                    case 9:
                        inventory.sortProductsByPrice();
                        break;
                    case 10: {
                        System.out.println("Enter the ID: ");
                        int productId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter the new name: ");
                        String newName = scanner.nextLine();
                        System.out.println("Enter the new price: ");
                        double newPrice = scanner.nextDouble();
                        inventory.updateProduct(productId, newName, newPrice);
                        break;
                    }
                    case 11: {
                        System.out.println("Exiting the program...");
                        break;
                    }
                    default:
                        System.out.println("Invalid option");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine();
                option = 0;
            }
        } while (option != 11);
        scanner.close();
    }
}
