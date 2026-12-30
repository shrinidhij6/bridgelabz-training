package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class MultiplicationTable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = number * (i + 1);
        }

        for (int i = 0; i < array.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + array[i]);
        }

        sc.close();
    }
}

