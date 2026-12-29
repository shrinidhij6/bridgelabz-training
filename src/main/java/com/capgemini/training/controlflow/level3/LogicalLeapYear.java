package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Prints whether a given year is a leap year or not using logical operators.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class LogicalLeapYear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a year: ");

        int year = sc.nextInt();

        if (year >= 1582 && (year % 400 == 0 || (year % 100 != 0 && year % 4 == 0))) {
            System.out.println("It is a leap year");
        } else {
            System.out.println("It is not a leap year");
        }

        sc.close();
    }
}
