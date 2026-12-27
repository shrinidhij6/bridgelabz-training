package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts a temperature from Celsius to Fahrenheit.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class CelsiusToFahrenheit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter temperature in Celsius:");
		double celsius = sc.nextDouble();

		double fahrenheitResult = (celsius * 9.0 / 5.0) + 32.0;

		System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

		sc.close();
	}
}
