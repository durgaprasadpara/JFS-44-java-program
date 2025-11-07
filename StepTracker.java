package com.codegnan.oop;

import java.util.Scanner;

class StepTracker {
    int steps;

    // Method to set steps
    void setSteps(int s) {
        steps = s;
    }

    // Method to display performance message
    void displayMessage() {
        if (steps > 10000) {
            System.out.println("Excellent!");
        } else if (steps >= 5000 && steps <= 10000) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep going!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int steps = sc.nextInt();

        StepTracker tracker = new StepTracker();
        tracker.setSteps(steps);
        tracker.displayMessage();

        sc.close();
    }
}

