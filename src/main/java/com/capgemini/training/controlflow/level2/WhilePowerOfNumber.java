package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the power of a number using a while loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class WhilePowerOfNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		System.out.print("Enter the power: ");

		int power = sc.nextInt();

		int result = 1;
		int counter = 0;

		if (number > 0 && power > 0) {

			while (counter < power) {
				result = result * number;
				counter++;
			}

			System.out.println("The power of " + number + " raised to " + power + " is " + result);

		} else {
			System.out.println("Enter positive integers");
		}

		sc.close();
	}
}
