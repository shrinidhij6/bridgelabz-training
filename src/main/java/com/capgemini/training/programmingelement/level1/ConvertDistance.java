package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts a distance in kilometers to miles from user input.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class ConvertDistance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the distance in kilometers:");
		double km = sc.nextDouble();

		double miles = km / 1.6;

		System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
		sc.close();
	}
}