package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Stores up to 10 positive numbers in an array and displays their sum.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class ArraySum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] array = new double[10];
        double total = 0.0;

        int index = 0;

        while (true) {

            if (index == 10) {
                break;
            }

            System.out.print("Enter a number: ");
            double number = sc.nextDouble();

            if (number <= 0) {
                break;
            }

            array[index] = number;
            index++;

        }

        for (int i = 0; i < index; i++) {
            System.out.println("Number at index " + i + " is " + array[i]);
            total += array[i];
        }

        System.out.println("Total value: " + total);

        sc.close();
    }
}




