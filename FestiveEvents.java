package com.codegnan.oop;

import java.util.Scanner;

class FestiveEvents {
    private static int totalTickets = 0;  // shared across all concerts
    private int[] concertTickets;         // tickets for each concert

    // Constructor
    public FestiveEvents(int[] tickets) {
        concertTickets = tickets;
        // Initialize static total
        totalTickets = 0;
        for (int t : tickets) {
            totalTickets += t;
        }
    }

    // Static method to update total tickets
    public static void updateTotalTickets(int count) {
        if (count >= 0 && totalTickets + count <= 5000 * 100) { // overall cap (assuming 100 concerts max)
            totalTickets += count;
        }
    }

    // Non-static method to update tickets for a specific concert
    public void updateConcertTickets(int index, int count) {
        if (index >= 0 && index < concertTickets.length && count >= 0) {
            if (concertTickets[index] + count <= 5000) {
                concertTickets[index] += count;
                totalTickets += count; // reflect in total too
            }
        }
    }

    // Getter for total
    public static int getTotalTickets() {
        return totalTickets;
    }

    // Display updated concert ticket array
    public void displayConcerts() {
        for (int i = 0; i < concertTickets.length; i++) {
            System.out.print(concertTickets[i]);
            if (i < concertTickets.length - 1)
                System.out.print(" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of concerts
        int[] tickets = new int[n];
        for (int i = 0; i < n; i++) {
            tickets[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        int staticTickets = sc.nextInt();
        int instanceTickets = sc.nextInt();

        // Create event tracker
        FestiveEvents event = new FestiveEvents(tickets);

        // Update static total
        FestiveEvents.updateTotalTickets(staticTickets);

        // Update specific concert
        event.updateConcertTickets(index, instanceTickets);

        // Output results
        System.out.println(FestiveEvents.getTotalTickets());
        event.displayConcerts();

        sc.close();
    }
}
