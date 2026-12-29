package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a given number is a prime number or not.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class PrimeNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= number; i++) {
                if (number % i == 0) {
                    if (i != number) {
                        isPrime = false;
                        break;
                    }
                }
            }
        }

        if (isPrime) {
            System.out.println("It is a prime number");
        } else {
            System.out.println("It is not a prime number");
        }

        sc.close();
    }
}