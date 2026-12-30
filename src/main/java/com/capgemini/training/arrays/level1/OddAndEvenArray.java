package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Separates numbers from 1 to the given number into odd and even arrays and displays them.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class OddAndEvenArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("It is not a natural number");
            sc.close();
            return;
        }

        int[] oddArray = new int[number / 2 + 1];
        int[] evenArray = new int[number / 2 + 1];

        int oddIndex = 0;
        int evenIndex = 0;

        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenArray[evenIndex] = i;
                evenIndex++;
            } else {
                oddArray[oddIndex] = i;
                oddIndex++;
            }
        }

        System.out.println("The even numbers between 1 and " + number + " are: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.println(evenArray[i] + " ");
        }

        System.out.println("The odd numbers between 1 and " + number + " are: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.println(oddArray[i] + " ");
        }

        sc.close();
    }
}
