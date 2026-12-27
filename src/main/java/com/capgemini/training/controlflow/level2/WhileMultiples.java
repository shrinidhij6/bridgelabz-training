package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds all multiples of a number below 100 using a while loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class WhileMultiples {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number less than 100: ");

		int number = sc.nextInt();

		if (number > 0 && number < 100) {

			int counter = 100;

			while (counter >= 1) {

				if (counter % number == 0) {
					System.out.println(counter);
				}

				counter--;
			}

		} else {
			System.out.println("Enter a positive integer less than 100");
		}

		sc.close();
	}
}
