package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Finds the factors of a given number, stores them in an array, and displays them.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class FactorsOfNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number");
            sc.close();
            return;
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;

                    int[] temp = new int[maxFactor];

                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    factors = temp;
                }

                factors[index] = i;
                index++;
            }
        }

        System.out.println("Factors of " + number + " are:");

        for (int i = 0; i < index; i++) {
            System.out.println(factors[i]);
        }

        sc.close();
    }
}