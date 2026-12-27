package com.diegogomez.util;

import com.diegogomez.model.Product;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

public class ProductFileManager {

    private static final String FILE_NAME = "products.csv";

    public void saveProducts(ArrayList<Product> products) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Product product : products) {
                String line = product.getId() + "," +
                        product.getName() + "," +
                        product.getPrice() + "," +
                        product.getStock();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving products: " + e.getMessage());
        }
    }

    public ArrayList<Product> loadProducts() {
        ArrayList<Product> products = new ArrayList<>();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return products;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];
                        double price = Double.parseDouble(data[2]);
                        int stock = Integer.parseInt(data[3]);
                        Product product = new Product(id, name, price, stock);
                        products.add(product);
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid product data: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading products: " + e.getMessage());
        }
        return products;
    }
}