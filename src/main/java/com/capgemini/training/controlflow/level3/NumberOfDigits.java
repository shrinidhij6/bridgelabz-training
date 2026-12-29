package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Counts the number of digits in an integer.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class NumberOfDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        int count = 0;

        if (number == 0) {
            count = 1;
        } else {
            while (number != 0) {
                number = number / 10;
                count++;
            }
        }

        System.out.println("Number of digits: " + count);

        sc.close();
    }
}