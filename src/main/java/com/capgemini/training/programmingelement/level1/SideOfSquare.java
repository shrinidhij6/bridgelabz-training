package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the side of a square from its perimeter.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class SideOfSquare {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the perimeter of the square:");
		double perimeter = sc.nextDouble();

		double side = perimeter / 4;

		System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
		sc.close();
	}
}