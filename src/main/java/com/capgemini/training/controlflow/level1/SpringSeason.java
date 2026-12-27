package com.capgemini.training.controlflow.level1;

/**
 * Checks whether a month and day fall in the spring season.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class SpringSeason {
	public static void main(String[] args) {

		int month = Integer.parseInt(args[0]);

		int day = Integer.parseInt(args[1]);

		if (month < 1 || month > 12 || day < 1 || day > 31) {

			System.out.println("Not a Spring Season");

		} else if (month == 3 && day >= 20) {

			System.out.println("Its a Spring Season");

		} else if (month == 4 || month == 5) {

			System.out.println("Its a Spring Season");

		} else if (month == 6 && day <= 20) {

			System.out.println("Its a Spring Season");

		} else {

			System.out.println("Not a Spring Season");

		}
	}
}