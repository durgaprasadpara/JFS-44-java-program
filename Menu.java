package com.codegnan.oop;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name =sc.nextLine();
        double price = Double.parseDouble(sc.nextLine());
        String category = sc.nextLine();

        try {
            MenuItem item = new MenuItem(name, price, category);
            item.displayItem();
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
