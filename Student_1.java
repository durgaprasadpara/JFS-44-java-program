package com.codegnan.oop;

public class Student_1 {
    // Instance Variables
    String name;
    int rollNumber;
    int[] marks = new int[3];

    // Default Constructor
    public Student_1() {
        name = "Unknown";
        rollNumber = 0;
        marks[0] = 0;
        marks[1] = 0;
        marks[2] = 0;
    }

    // Parameterized Constructor
    public Student_1(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display student details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.print("Marks: ");
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
    }

    // Method to calculate total marks
    public int calculateTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    // Method to calculate average marks
    public double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }
}
