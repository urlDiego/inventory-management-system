package com.diegogomez.repository;

import com.diegogomez.model.Product;
import com.diegogomez.util.ProductFileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CsvProductRepository implements ProductRepository {

    private final ProductFileManager fileManager = new ProductFileManager();
    private final ArrayList<Product> products = new ArrayList<>();

    public CsvProductRepository() {
        products.addAll(fileManager.loadProducts());
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    @Override
    public Optional<Product> findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == product.getId()) {
                products.set(i, product);
                fileManager.saveProducts(products);
                return;
            }
        }
        products.add(product);
        fileManager.saveProducts(products);
    }

    @Override
    public void deleteById(int id) {
        products.removeIf(p -> p.getId() == id);
        fileManager.saveProducts(products);
    }
}