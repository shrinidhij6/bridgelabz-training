package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate, and time.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class SimpleInterest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter principal amount:");
		double principal = sc.nextDouble();

		System.out.println("Enter rate of interest:");
		double rate = sc.nextDouble();

		System.out.println("Enter time period:");
		double time = sc.nextDouble();

		double simpleInterest = (principal * rate * time) / 100.0;

		System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal
				+ ", Rate of Interest " + rate + " and Time " + time);

		sc.close();
	}
}
