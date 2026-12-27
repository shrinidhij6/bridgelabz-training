package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates total purchase price from unit price and quantity.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class TotalPrice {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the unit price:");
		double unitPrice = sc.nextDouble();

		System.out.println("Enter the quantity:");
		int quantity = sc.nextInt();

		double totalPrice = unitPrice * quantity;

		System.out.println("The total purchase price is INR " + totalPrice + " if the quantity " + quantity
				+ " and unit price is INR " + unitPrice);
		sc.close();
	}
}