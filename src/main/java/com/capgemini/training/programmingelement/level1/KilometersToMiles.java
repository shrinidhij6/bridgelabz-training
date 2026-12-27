package com.capgemini.training.programmingelement.level1;

/**
 * Converts a distance in kilometers to miles.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class KilometersToMiles {
	public static void main(String[] args) {
		double kilometer = 10.8;
		double miles = kilometer / 1.6;

		System.out.println("The distance " + kilometer + " km in miles is " + miles);
	}
}