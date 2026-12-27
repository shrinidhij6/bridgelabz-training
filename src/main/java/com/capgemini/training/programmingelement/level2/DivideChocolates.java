package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Divides chocolates equally among children and calculates the remainder.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class DivideChocolates {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter total number of chocolates:");
		int numberOfChocolates = sc.nextInt();

		System.out.println("Enter number of children:");
		int numberOfChildren = sc.nextInt();

		int chocolatesPerChild = numberOfChocolates / numberOfChildren;
		int remainingChocolates = numberOfChocolates % numberOfChildren;

		System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
				+ " and the number of remaining chocolates are " + remainingChocolates);

		sc.close();
	}
}
