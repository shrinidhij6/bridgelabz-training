package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates sum of numbers entered by the user until zero is entered.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class SumUntilZero {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double sum = 0.0;

		System.out.println("Enter a number:");

		double number = sc.nextDouble();

		while (number != 0) {
			sum += number;
			System.out.println("Enter a number:");
			number = sc.nextDouble();
		}

		System.out.println("Total sum is " + sum);

		sc.close();
	}
}
