package com.example.store.exception;

public class DuplicateNameException extends RuntimeException{
    public DuplicateNameException(String resource, String name) {
        super("A " + resource + " named '" + name + "' already exists");
    }
}
