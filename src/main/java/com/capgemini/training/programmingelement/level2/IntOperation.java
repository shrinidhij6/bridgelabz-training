package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluates integer arithmetic expressions to demonstrate operator precedence.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class IntOperation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter value for a:");
		int a = sc.nextInt();

		System.out.println("Enter value for b:");
		int b = sc.nextInt();

		System.out.println("Enter value for c:");
		int c = sc.nextInt();

		int op1 = a + b * c;
		int op2 = a * b + c;
		int op3 = c + a / b;
		int op4 = a % b + c;

		System.out.println("The results of Int Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4);

		sc.close();
	}
}
