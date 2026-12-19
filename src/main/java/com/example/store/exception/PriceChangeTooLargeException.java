package com.example.store.exception;

public class PriceChangeTooLargeException extends ConflictException {

    public PriceChangeTooLargeException(int oldPrice, int newPrice) {
        super("Price cannot change by more than 50% in one update: current price is "
                + oldPrice + ", new price " + newPrice + " is not allowed. "
                + "It must be between " + ((oldPrice + 1) / 2) + " and " + (oldPrice + oldPrice / 2));
    }
}