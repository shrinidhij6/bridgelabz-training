package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether an integer is divisible by five.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class DivisibleByFive {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		
		int number = sc.nextInt();

		boolean isDivisible = (number % 5 == 0);

		System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

		sc.close();
	}
}
