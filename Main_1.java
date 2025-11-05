package com.codegnan.oop;

import java.util.*;

public class Main_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        String name = sc.nextLine();
        int rollNumber = sc.nextInt();
        int gradeLevel = sc.nextInt();

        try {
            Student_2 s = new Student_2(name, rollNumber, gradeLevel);
            s.showProfile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
