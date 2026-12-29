package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Prints whether a given year is a leap year or not.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class LeapYear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a year: ");

        int year = sc.nextInt();

        if (year >= 1582) {
            if (year % 400 == 0) {
                System.out.println("It is a leap year");
            } else if (year % 100 == 0) {
                System.out.println("It is not a leap year");
            } else if (year % 4 == 0) {
                System.out.println("It is a leap year");
            } else {
                System.out.println("It is not a leap year");
            }
        } else {
            System.out.println("Enter a year >= 1582");
        }

        sc.close();
    }
}
