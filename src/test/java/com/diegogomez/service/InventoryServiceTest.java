package com.diegogomez.service;

import com.diegogomez.exception.ProductNotFoundException;
import com.diegogomez.model.Product;
import com.diegogomez.repository.InMemoryProductRepository;
import com.diegogomez.exception.DuplicateProductException;
import com.diegogomez.exception.InvalidProductException;
import com.diegogomez.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {

    private InventoryService service;

    @BeforeEach
    void setUp() {
        service = new InventoryService(new InMemoryProductRepository());
    }

    @Test
    void addProduct_validProduct_isSaved() {
        Product laptop = new Product(1, "Laptop", 15000.0, 10);

        service.addProduct(laptop);

        assertEquals(1, service.getAllProducts().size());
    }

    @Test
    void addProduct_duplicateId_throwsException() {
        service.addProduct(new Product(1, "Laptop", 15000.0, 10));

        assertThrows(DuplicateProductException.class,
                () -> service.addProduct(new Product(1, "Mouse", 350.0, 25)));
    }

    @Test
    void addProduct_negativePrice_throwsException() {
        assertThrows(InvalidProductException.class,
                () -> service.addProduct(new Product(2, "Mouse", -100.0, 25)));
    }

    @Test
    void addProduct_emptyName_throwsException() {
        assertThrows(InvalidProductException.class,
                () -> service.addProduct(new Product(3, "", 100.0, 25)));
    }

    @Test
    void addProduct_nameWithComma_throwsException() {
        assertThrows(InvalidProductException.class,
                () -> service.addProduct(new Product(4, "Mouse, Wireless", 100.0, 25)));
    }

    @Test
    void findProductById_nonExistingId_throwsException() {
        assertThrows(ProductNotFoundException.class,
                () -> service.findProductById(999));
    }

    @Test
    void updateStock_validStock_updatesProduct() {
        service.addProduct(new Product(1, "Laptop", 15000.0, 10));

        service.updateStock(1, 50);

        assertEquals(50, service.findProductById(1).getStock());
    }

    @Test
    void updateStock_negativeStock_throwsException() {
        service.addProduct(new Product(1, "Laptop", 15000.0, 10));

        assertThrows(InvalidProductException.class,
                () -> service.updateStock(1, -50));
        assertEquals(10, service.findProductById(1).getStock());
    }

    @Test
    void deleteProduct_existingProduct_removesProduct() {
        service.addProduct(new Product(1, "Laptop", 15000.0, 10));

        service.deleteProduct(1);

        assertThrows(ProductNotFoundException.class,
                () -> service.findProductById(1));
    }

    @Test
    void calculateInventoryValue_twoProducts_returnsTotal() {
        service.addProduct(new Product(1, "Laptop", 15000.0, 10));
        service.addProduct(new Product(2, "Mouse", 350.0, 25));

        double actualValue = service.calculateInventoryValue();

        assertEquals(158750.0, actualValue, 0.001);
    }
}