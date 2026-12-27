package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether the first of three integers is the smallest.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class FirstSmallestOfThree {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number:");
		
		int number1 = sc.nextInt();

		System.out.println("Enter second number:");
		
		int number2 = sc.nextInt();

		System.out.println("Enter third number:");
		
		int number3 = sc.nextInt();

		boolean isSmallest = (number1 <= number2 && number1 <= number3);

		System.out.println("Is the first number the smallest? " + isSmallest);

		sc.close();
	}
}
