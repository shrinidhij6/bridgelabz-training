package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number from 6 to 9.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class MultiplicationTable {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");

		int number = sc.nextInt();

		for (int i = 6; i <= 9; i++) {
			System.out.println(number + " * " + i + " = " + (number * i));
		}

		sc.close();
	}
}
