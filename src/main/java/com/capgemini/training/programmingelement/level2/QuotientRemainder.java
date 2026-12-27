package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates the quotient and remainder of two integers.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class QuotientRemainder {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first number:");
		int number1 = sc.nextInt();

		System.out.println("Enter the second number:");
		int number2 = sc.nextInt();

		int quotient = number1 / number2;
		int remainder = number1 % number2;

		System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder + " of two number " + number1
				+ " and " + number2);

		sc.close();
	}
}
