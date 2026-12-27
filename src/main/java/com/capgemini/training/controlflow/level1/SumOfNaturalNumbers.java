package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether an input is a natural number and calculates the sum of the
 * natural numbers till the given number.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class SumOfNaturalNumbers {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");

		int number = sc.nextInt();

		if (number >= 1) {
			int sum = number * (number + 1) / 2;
			System.out.println("The sum of " + number + " natural numbers is " + sum);
		} else {
			System.out.println("The number " + number + " is not a natural number");
		}

		sc.close();
	}
}
