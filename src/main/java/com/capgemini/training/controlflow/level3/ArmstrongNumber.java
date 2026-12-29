package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given number is an Armstrong number or not.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        int sum = 0;
        int originalNumber = number;

        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum = sum + digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        if (number == sum) {
            System.out.println("It is an Armstrong number");
        } else {
            System.out.println("It is not an Armstrong number");
        }

        sc.close();
    }
}
