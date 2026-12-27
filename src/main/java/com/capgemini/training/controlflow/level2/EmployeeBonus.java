package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculates the bonus of an employee based on years of service.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class EmployeeBonus {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter salary: ");

		double salary = sc.nextDouble();

		System.out.print("Enter years of service: ");

		int yearsOfService = sc.nextInt();

		double bonusAmount = 0;

		if (yearsOfService > 5) {
			bonusAmount = salary * 0.05;
		}

		System.out.println("The bonus amount is " + bonusAmount);

		sc.close();
	}
}
