package org.example;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String id) {
        super("No se encontró el item con ID: " + id);
    }
}