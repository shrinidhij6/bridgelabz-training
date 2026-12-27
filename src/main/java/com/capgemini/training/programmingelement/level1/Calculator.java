package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Performs addition, subtraction, multiplication, and division on two numbers.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first number:");
		double number1 = sc.nextDouble();

		System.out.println("Enter the second number:");
		double number2 = sc.nextDouble();

		double addition = number1 + number2;
		double subtraction = number1 - number2;
		double multiplication = number1 * number2;
		double division = 0;

		if (number2 != 0) {
			division = number1 / number2;
		} else {
			System.out.println("Division by zero is not allowed.");
		}

		System.out.println("The addition, subtraction, multiplication and division value of 2 numbers " + number1
				+ " and " + number2 + " is " + addition + ", " + subtraction + ", " + multiplication + ", and "
				+ division);
		sc.close();
	}
}