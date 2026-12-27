package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a given integer to one using a for loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ForCountdown {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter start value:");

		int number = sc.nextInt();

		for (int i = number; i >= 1; i--) {
			System.out.println(i);
		}

		sc.close();
	}
}
