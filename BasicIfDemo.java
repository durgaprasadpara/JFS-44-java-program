package com.codegnan.controlstatements;

import java.util.Scanner;

public class BasicIfDemo {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Number");
		int number = scanner.nextInt();
		if (number>0) {
			System.out.println("The Number "+number +" positive");
		}else {
			System.out.println("The Number "+number +" negative");
		}
		System.out.println("This statement always execute");

	}

}
