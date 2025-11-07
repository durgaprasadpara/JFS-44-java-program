package com.codegnan.oop;

import java.util.Scanner;

class Student_0 {
    String name;
    int[] marks;

    // Method to set student details
    void setDetails(String n, int[] m) {
        name = n;
        marks = m;
    }

    // Method to calculate total marks
    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    // Method to calculate average marks
    double calculateAverage() {
        int total = calculateTotal();
        return (double) total / marks.length;
    }

    // Method to display student details
    void displayDetails() {
        int total = calculateTotal();
        double average = calculateAverage();
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Marks: %.2f\n", average);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        System.out.println("Enter marks for " + n + " subjects:");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }

        // Create Student object and display details
        Student_0 s = new Student_0();
        s.setDetails(name, marks);
        s.displayDetails();

        sc.close();
    }
}

