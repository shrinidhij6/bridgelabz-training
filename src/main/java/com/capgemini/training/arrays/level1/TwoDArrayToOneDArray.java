package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Creates a 2D array and copies it into a 1D array.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class TwoDArrayToOneDArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int columns = sc.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Rows and columns must be positive numbers");
            sc.close();
            return;
        }

        int[][] matrix = new int[rows][columns];

        System.out.println("Enter the elements of the matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int[] array = new int[rows * columns];
        int index = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        System.out.println("Elements of the 1D array:");

        for (int i = 0; i < index; i++) {
            System.out.println(array[i]);
        }

        sc.close();
    }
}
