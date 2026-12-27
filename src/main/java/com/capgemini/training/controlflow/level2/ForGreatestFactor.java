package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number beside itself using a for loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ForGreatestFactor {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		int greatestFactor = 1;

		if (number > 0) {

			for (int i = number - 1; i >= 1; i--) {

				if (number % i == 0) {
					greatestFactor = i;
					break;
				}

			}

			System.out.println("The greatest factor of " + number + " beside itself is " + greatestFactor);
		} else {
			System.out.println("The number is not a positive integer");
		}

		sc.close();
	}
}
