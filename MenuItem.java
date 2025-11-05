package com.codegnan.oop;

import java.util.Scanner;

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

class MenuItem {
    private String name;
    private double price;
    private String category;

    public MenuItem(String name, double price, String category) throws InvalidInputException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidInputException("Name must not be empty");
        if (category == null || category.trim().isEmpty())
            throw new InvalidInputException("Category must not be empty");
        if (price <= 0)
            throw new InvalidInputException("Price must be positive");

        this.name = name;
        this.price = price;
        this.category = category;
    }

    public void displayItem() {
        System.out.println("Item: " + name + ", Price: " + price + ", Category: " + category);
    }
}



