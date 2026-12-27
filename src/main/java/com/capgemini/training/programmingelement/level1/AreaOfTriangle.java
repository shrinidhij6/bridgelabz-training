package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the area of a triangle in square inches and square centimeters.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class AreaOfTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the base of the triangle in inches:");
		double base = sc.nextDouble();

		System.out.println("Enter the height of the triangle in inches:");
		double height = sc.nextDouble();

		double areaInches = 0.5 * base * height;
		double areaCentimetres = areaInches * 6.452;

		System.out.println("The area of the triangle in square inches is " + areaInches + " and square centimeters is "
				+ areaCentimetres);
		sc.close();
	}
}