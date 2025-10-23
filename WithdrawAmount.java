package com.codegnan.controlstatements;

import java.util.Scanner;

public class WithdrawAmount {

	public static void main(String[] args) {
		double balance = 1000;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter withdrawAmount");
		double withdrawAmount =scanner.nextDouble();
		if (withdrawAmount <=balance) {
			balance -=withdrawAmount;
			System.out.println("withdrweal succesful .Remaing balance is " + balance);
		}else {
			System.out.println("insufficent balance");
			
			
		}
		
		

	}

}
