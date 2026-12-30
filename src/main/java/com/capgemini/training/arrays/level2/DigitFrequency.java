package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Finds the frequency of each digit in a number.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class DigitFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");

        int number = sc.nextInt();

        int temp = number;
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp /= 10;
            }
        }

        int[] digits = new int[count];
        int index = 0;

        if (number == 0) {
            digits[index] = 0;
        } else {
            while (number != 0) {
                digits[index] = number % 10;
                number /= 10;
                index++;
            }
        }

        int[] frequency = new int[10];

        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("Digit frequencies:");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + ": " + frequency[i]);
            }
        }

        sc.close();
    }
}
