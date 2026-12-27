package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates the factorial of a natural number using a for loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ForFactorial {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		
		int number = sc.nextInt();

		if (number >= 0) {
			
			long factorial = 1;

			for (int i = 1; i <= number; i++) {
				factorial *= i;
			}

			System.out.println("Factorial of " + number + " is " + factorial);
		} else {
			System.out.println("The number " + number + " is not a natural number");
		}

		sc.close();
	}
}
