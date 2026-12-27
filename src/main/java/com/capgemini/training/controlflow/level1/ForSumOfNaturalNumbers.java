package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates the sum of natural numbers using a for loop and a formula and
 * compares them.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ForSumOfNaturalNumbers {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");

		int number = sc.nextInt();

		if (number >= 1) {

			int loopSum = 0;

			for (int i = 1; i <= number; i++) {
				loopSum += i;
			}

			int formulaSum = number * (number + 1) / 2;

			if (loopSum == formulaSum) {
				System.out.println("For loop sum: " + loopSum + ", Formula sum: " + formulaSum + ", Results match");
			} else {
				System.out.println(
						"For loop sum: " + loopSum + ", Formula sum: " + formulaSum + ", Results do not match");
			}

		} else {
			System.out.println("The number " + number + " is not a natural number");
		}

		sc.close();
	}
}
