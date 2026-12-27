package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a given integer is positive, negative, or zero.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class CheckNumberSign {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");

		int number = sc.nextInt();

		if (number > 0) {
			System.out.println("positive");
		} else if (number < 0) {
			System.out.println("negative");
		} else {
			System.out.println("zero");
		}

		sc.close();
	}
}
