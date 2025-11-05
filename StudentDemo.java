package com.codegnan.oop;

public class StudentDemo {
    public static void main(String[] args) {
        // Object using default constructor
        Student_1 s1 = new Student_1();

        // Object using parameterized constructor
        int[] marks = {85, 90, 80};
        Student_1 s2 = new Student_1("Rahul", 101, marks);

        // Display and calculate for first student
        System.out.println("=== Student 1 Details ===");
        s1.displayDetails();
        System.out.println("Total Marks: " + s1.calculateTotal());
        System.out.println("Average Marks: " + s1.calculateAverage());
        System.out.println();

        // Display and calculate for second student
        System.out.println("=== Student 2 Details ===");
        s2.displayDetails();
        System.out.println("Total Marks: " + s2.calculateTotal());
        System.out.println("Average Marks: " + s2.calculateAverage());
    }
}
