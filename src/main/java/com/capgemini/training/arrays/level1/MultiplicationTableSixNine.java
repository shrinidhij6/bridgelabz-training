package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Calculates and displays the multiplication table of a given number from 6 to 9.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class MultiplicationTableSixNine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] array = new int[4];

        int index = 0;

        for (int i = 6; i <= 9; i++) {
            array[index] = number * i;
            index++;
        }

        index = 0;
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + array[index]);
            index++;
        }

        sc.close();
    }
}
