package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the factors of a number using a while loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class WhileFactors {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		if (number > 0) {

			int counter = 1;

			while (counter < number) {
				if (number % counter == 0) {
					System.out.println(counter);
				}

				counter++;
			}

		} else {
			System.out.println("The number is not a positive integer");
		}

		sc.close();
	}
}
