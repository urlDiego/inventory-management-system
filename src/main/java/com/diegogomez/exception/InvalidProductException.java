package com.diegogomez.exception;

public class InvalidProductException extends InventoryException {
    public InvalidProductException(String message) {
        super(message);
    }
}
