package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts a temperature from Fahrenheit to Celsius.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class FahrenheitToCelsius {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter temperature in Fahrenheit:");
		double fahrenheit = sc.nextDouble();

		double celsiusResult = (fahrenheit - 32.0) * 5.0 / 9.0;

		System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

		sc.close();
	}
}
