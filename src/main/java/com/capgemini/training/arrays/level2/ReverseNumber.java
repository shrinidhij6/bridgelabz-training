package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Reverses a number using arrays.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");

        int number = sc.nextInt();

        int temp = number;
        int count = 0;

        while (temp != 0) {
            count++;
            temp /= 10;
        }

        int[] digits = new int[count];
        int index = count - 1;

        while (number != 0) {
            digits[index] = number % 10;
            number /= 10;
            index--;
        }

        int[] reversedDigits = new int[count];

        for (int i = 0; i < count; i++) {
            reversedDigits[i] = digits[count - 1 - i];
        }

        System.out.println("Reversed number:");
        for (int i = 0; i < count; i++) {
            System.out.print(reversedDigits[i]);
        }

        sc.close();
    }
}
