package com.codegnan.oop;

import java.util.*;

class GadgetHub {

    // Static method to compute total price of all items
    static int calculateTotalPrice(int[] prices) {
        if (prices == null || prices.length == 0)
            return 0;

        int total = 0;
        for (int price : prices) {
            if (price < 0) return 0; // invalid input
            total += price;
        }

        // If total exceeds 10000 → invalid, return 0
        if (total > 10000) {
            return 0;
        }
        return total;
    }

    // Non-static method to update a specific item's price
    int updatePrice(int[] prices, int index, String category) {
        if (prices == null || index < 0 || index >= prices.length || category == null)
            return 0;

        double updated = prices[index];

        if (category.equalsIgnoreCase("electronics")) {
            updated = updated * 1.1;
        } else if (category.equalsIgnoreCase("appliances")) {
            updated = updated * 1.2;
        } else {
            return 0; // invalid category
        }

        if (updated > 10000) {
            updated = 10000; // cap at 10000
        }

        return (int) Math.floor(updated); // round down
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        String category = sc.next();

        // Static method call
        int totalPrice = GadgetHub.calculateTotalPrice(prices);

        // Non-static method call
        GadgetHub gh = new GadgetHub();
        int updatedPrice = gh.updatePrice(prices, index, category);

        System.out.println(totalPrice + " " + updatedPrice);

        sc.close();
    }
}
