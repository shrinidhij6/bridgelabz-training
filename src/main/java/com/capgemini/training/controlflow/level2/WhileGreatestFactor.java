package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the greatest factor of a number beside itself using a while loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class WhileGreatestFactor {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		int greatestFactor = 1;

		if (number > 0) {

			int counter = number - 1;

			while (counter >= 1) {

				if (number % counter == 0) {
					greatestFactor = counter;
					break;
				}

				counter--;

			}

			System.out.println("The greatest factor of " + number + " beside itself is " + greatestFactor);
		} else {
			System.out.println("The number is not a positive integer");
		}

		sc.close();
	}
}
