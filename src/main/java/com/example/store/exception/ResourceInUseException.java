package com.example.store.exception;

public class ResourceInUseException extends ConflictException {
    public ResourceInUseException(String resource, Long id) {
        super("Cannot delete " + resource + " with id " + id + " because products still reference it");
    }
}