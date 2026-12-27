package com.diegogomez.service;

import com.diegogomez.model.Product;
import com.diegogomez.util.ProductFileManager;

import java.util.ArrayList;
import java.util.Comparator;

public class InventoryService {
    private final ProductFileManager fileManager = new ProductFileManager();
    private final ArrayList<Product> products = new ArrayList<>();

    public InventoryService() {
        products.addAll(fileManager.loadProducts());
    }

    public void addProduct(Product product) {
        Product existing = findProductById(product.getId());
        if (product.getPrice() < 0) {
            System.out.println("The price cannot be negative.");
            return;
        }
        if (product.getStock() < 0) {
            System.out.println("The stock cannot be negative.");
            return;
        }
        if (product.getName() == null || product.getName().isBlank()) {
            System.out.println("The product name cannot be empty.");
            return;
        }
        if (product.getName().contains(",")) {
            System.out.println("The product name cannot contain commas.");
            return;
        }
        if (product.getId() <= 0) {
            System.out.println("The ID must be greater than 0.");
            return;
        }
        if (existing != null) {
            System.out.println("A product with this ID already exists.");
        } else {
            products.add(product);
            System.out.println("Product registered successfully.");
            fileManager.saveProducts(products);
        }
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products registered.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void updateStock(int id, int newStock) {
        Product product = findProductById(id);
        if (product != null) {
            if (newStock >= 0) {
                product.setStock(newStock);
                System.out.println("Stock updated successfully: " + newStock);
                fileManager.saveProducts(products);
            } else {
                System.out.println("The new stock cannot be negative.");
            }
        } else {
            System.out.println("Product does not exist.");
        }
    }

    public void deleteProduct(int id) {
        Product product = findProductById(id);
        if (product != null) {
            products.remove(product);
            System.out.println("Product with ID " + id + " was deleted.");
            fileManager.saveProducts(products);
        } else {
            System.out.println("Product not found.");
        }
    }

    public double calculateInventoryValue() {
        if (products.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getStock();
        }
        return total;
    }

    public void listLowStockProducts(int minimumStock) {
        boolean found = false;
        for (Product p : products) {
            if (p.getStock() <= minimumStock) {
                System.out.println("Low-stock product: " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products with low stock.");
        }
    }

    public void searchProductsByName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Please enter a valid product name.");
            return;
        }
        boolean found = false;
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Product found: " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Product not found");
        }
    }

    public void sortProductsByPrice() {
        if (products.isEmpty()) {
            System.out.println("No products to sort.");
            return;
        }
        products.sort(Comparator.comparingDouble(Product::getPrice));
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void updateProduct(int id, String newName, double newPrice) {
        Product product = findProductById(id);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }
        if (newName == null || newName.isBlank()) {
            System.out.println("Product name not valid");
            return;
        }
        if (newName.contains(",")) {
            System.out.println("The product name cannot contain commas.");
            return;
        }
        if (newPrice < 0) {
            System.out.println("Product price not valid");
            return;
        }
        product.setName(newName);
        product.setPrice(newPrice);
        fileManager.saveProducts(products);
        System.out.println("Product updated: " + product);
    }
}
