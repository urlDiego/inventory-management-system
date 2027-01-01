package com.diegogomez.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.diegogomez.model.Product;

public class InMemoryProductRepository implements ProductRepository {
    private final ArrayList<Product> products = new ArrayList<>();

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
                return;
            }
        }
        products.add(product);
    }

    @Override
    public void deleteById(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}
