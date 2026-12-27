package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among three friends.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class YoungestTallestFriends {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter age of Amar: ");

		int amarAge = sc.nextInt();

		System.out.print("Enter height of Amar: ");

		double amarHeight = sc.nextDouble();

		System.out.print("Enter age of Akbar: ");

		int akbarAge = sc.nextInt();

		System.out.print("Enter height of Akbar: ");

		double akbarHeight = sc.nextDouble();

		System.out.print("Enter age of Anthony: ");

		int anthonyAge = sc.nextInt();

		System.out.print("Enter height of Anthony: ");

		double anthonyHeight = sc.nextDouble();

		if (amarAge <= akbarAge && amarAge <= anthonyAge) {
			System.out.println("The youngest friend is Amar");
		} else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
			System.out.println("The youngest friend is Akbar");
		} else {
			System.out.println("The youngest friend is Anthony");
		}

		if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
			System.out.println("The tallest friend is Amar");
		} else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
			System.out.println("The tallest friend is Akbar");
		} else {
			System.out.println("The tallest friend is Anthony");
		}

		sc.close();
	}
}
