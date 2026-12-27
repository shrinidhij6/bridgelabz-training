package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the discount amount and final discounted fee from user input.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class CalculateDiscount {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the student fee:");
		double fee = sc.nextDouble();

		System.out.println("Enter the university discount percentage:");
		double discountPercent = sc.nextDouble();

		double discount = fee * discountPercent / 100;
		double finalFee = fee - discount;

		System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
		sc.close();
	}
}