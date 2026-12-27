package com.capgemini.training.programmingelement.level1;

/**
 * Calculates Harry's age in 2024 based on birth year 2000.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class CalculateAge {
	public static void main(String[] args) {
		String name = "Harry";
		int birthYear = 2000;
		int currentYear = 2024;
		int age = currentYear - birthYear;

		System.out.println(name + "'s age in " + currentYear + " is " + age);
	}
}