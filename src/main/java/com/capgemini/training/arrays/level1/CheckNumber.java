package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Checks whether numbers are positive, negative, or zero, identifies even and odd positive numbers, and compares the first and last elements of the array.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class CheckNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter a number: ");
            numbers[i] = sc.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " is positive");
                if (numbers[i] % 2 == 0) {
                    System.out.println("It is even");
                } else {
                    System.out.println("It is odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative");
            } else {
                System.out.println("Number is zero");
            }
        }

        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are equal");

        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is greater");

        } else {
            System.out.println("Last element is greater");
        }

        sc.close();

    }
}
