package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts distance in feet to yards and miles.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class FeetToYardsAndMiles {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the distance in feet:");
		double distanceInFeet = sc.nextDouble();

		double distanceInYards = distanceInFeet / 3;
		double distanceInMiles = distanceInYards / 1760;

		System.out.println("The distance in yards is " + distanceInYards + " and miles is " + distanceInMiles);
		sc.close();
	}
}