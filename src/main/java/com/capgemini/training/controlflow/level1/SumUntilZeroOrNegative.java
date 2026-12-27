package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates the sum of numbers entered by the user until zero or a negative
 * number is entered.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class SumUntilZeroOrNegative {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double sum = 0.0;

		while (true) {

			System.out.println("Enter a number:");

			double number = sc.nextDouble();

			if (number <= 0) {
				break;
			}

			sum += number;

		}

		System.out.println("Total sum is " + sum);

		sc.close();
	}
}
