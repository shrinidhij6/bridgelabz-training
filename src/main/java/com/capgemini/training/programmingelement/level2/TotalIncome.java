package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates total income from salary and bonus.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class TotalIncome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter salary in INR:");
		double salary = sc.nextDouble();

		System.out.println("Enter bonus in INR:");
		double bonus = sc.nextDouble();

		double totalIncome = salary + bonus;

		System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR "
				+ totalIncome);

		sc.close();
	}
}
