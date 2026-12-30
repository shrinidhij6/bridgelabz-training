package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates the BMI and weight status using a 2D array.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class BMICalculator2DArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of persons:");

        int number = sc.nextInt();

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("Enter weight of person " + (i + 1) + " in kg:");
            personData[i][0] = sc.nextDouble();

            while (personData[i][0] < 0) {
                System.out.println("Please enter a positive weight:");
                personData[i][0] = sc.nextDouble();
            }

            System.out.println("Enter height of person " + (i + 1) + " in metres:");
            personData[i][1] = sc.nextDouble();

            while (personData[i][1] < 0) {
                System.out.println("Please enter a positive height:");
                personData[i][1] = sc.nextDouble();
            }
        }

        for (int i = 0; i < number; i++) {
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Height: " + personData[i][1] + " m");
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("BMI: " + personData[i][2]);
            System.out.println("Weight status: " + weightStatus[i]);
        }

        sc.close();
    }
}
