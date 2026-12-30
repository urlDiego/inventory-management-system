package com.diegogomez.exception;

public class DuplicateProductException extends InventoryException {
    public DuplicateProductException(String message) {
        super(message);
    }
}
