package com.diegogomez.service;

import com.diegogomez.exception.DuplicateProductException;
import com.diegogomez.exception.InvalidProductException;
import com.diegogomez.exception.ProductNotFoundException;
import com.diegogomez.model.Product;
import com.diegogomez.repository.ProductRepository;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class InventoryService {
    private final ProductRepository repository;

    public InventoryService(ProductRepository repository) {
        this.repository = repository;
    }

    public void addProduct(Product product) {
        if (product.getPrice() < 0) {
            throw new InvalidProductException("The price cannot be negative.");
        }
        if (product.getStock() < 0) {
            throw new InvalidProductException("The stock cannot be negative.");
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new InvalidProductException("The product name cannot be empty.");
        }
        if (product.getName().contains(",")) {
            throw new InvalidProductException("The product name cannot contain commas.");
        }
        if (product.getId() <= 0) {
            throw new InvalidProductException("The product ID must be a positive integer.");
        }
        if (repository.findById(product.getId()).isPresent()) {
            throw new DuplicateProductException("A product with this ID already exists.");
        }
        repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product findProductById(int id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found."));
    }

    public void updateStock(int id, int newStock) {
        Product product = findProductById(id);
        if (newStock < 0) {
            throw new InvalidProductException("The stock cannot be negative.");
        }
        product.setStock(newStock);
        repository.save(product);
    }

    public void deleteProduct(int id) {
        repository.deleteById(id);
    }

    public double calculateInventoryValue() {
        List<Product> products = repository.findAll();
        if (products.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getStock();
        }
        return total;
    }

    public List<Product> getLowStockProducts(int minimumStock) {
        if (minimumStock < 0) {
            throw new InvalidProductException("The minimum stock cannot be negative.");
        }
        List<Product> lowStock = new ArrayList<>();
        for (Product p : repository.findAll()) {
            if (p.getStock() <= minimumStock) {
                lowStock.add(p);
            }
        }
        return lowStock;
    }

    public List<Product> searchProductsByName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidProductException("The product name cannot be empty.");
        }
        List<Product> results = new ArrayList<>();
        List<Product> products = repository.findAll();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(p);
            }
        }
        return results;
    }

    public List<Product> getProductsSortedByPrice() {
        List<Product> products = repository.findAll();
        products.sort(Comparator.comparingDouble(Product::getPrice));
        return products;
    }

    public void updateProduct(int id, String newName, double newPrice) {
        Product product = findProductById(id);
        if (newName == null || newName.isBlank()) {
            throw new InvalidProductException("The product name cannot be empty.");
        }
        if (newName.contains(",")) {
            throw new InvalidProductException("The product name cannot contain commas.");
        }
        if (newPrice < 0) {
            throw new InvalidProductException("The product price cannot be negative.");
        }
        product.setName(newName);
        product.setPrice(newPrice);
        repository.save(product);
    }
}
