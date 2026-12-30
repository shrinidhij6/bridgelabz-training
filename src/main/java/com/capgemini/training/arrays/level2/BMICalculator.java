package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates the BMI and weight status of persons.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class BMICalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of persons:");

        int numberOfPersons = sc.nextInt();

        double[] weight = new double[numberOfPersons];
        double[] height = new double[numberOfPersons];
        double[] bmi = new double[numberOfPersons];
        String[] weightStatus = new String[numberOfPersons];

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("Enter weight of person " + (i + 1) + " in kg:");
            weight[i] = sc.nextDouble();

            System.out.println("Enter height of person " + (i + 1) + " in metres:");
            height[i] = sc.nextDouble();
        }

        for (int i = 0; i < numberOfPersons; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);

            if (bmi[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Height: " + height[i] + " m");
            System.out.println("Weight: " + weight[i] + " kg");
            System.out.println("BMI: " + bmi[i]);
            System.out.println("Weight status: " + weightStatus[i]);
        }

        sc.close();
    }
}

