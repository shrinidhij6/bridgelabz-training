package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the power of a number using a for loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ForPowerOfNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		System.out.print("Enter the power: ");

		int power = sc.nextInt();

		int result = 1;

		if (number > 0 && power > 0) {

			for (int i = 1; i <= power; i++) {
				result = result * number;
			}

			System.out.println("The power of " + number + " raised to " + power + " is " + result);

		} else {
			System.out.println("Enter positive integers");
		}

		sc.close();
	}
}
