package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts a weight from pounds to kilograms.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class PoundsToKilograms {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter weight in pounds:");
		double weightInPounds = sc.nextDouble();

		double poundsToKgFactor = 2.2;
		double weightInKg = weightInPounds / poundsToKgFactor;

		System.out.println("The weight of the person in pound is " + weightInPounds + " and in kg is " + weightInKg);

		sc.close();
	}
}
