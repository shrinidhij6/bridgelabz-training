package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculates the BMI of a person and determines their weight status.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class CalculateBMI {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");

        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");

        double height = sc.nextDouble();

        height = height / 100;

        double bmi = weight / (height * height);

        System.out.println("BMI: " + bmi);

        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi < 25) {
            System.out.println("Normal weight");
        } else if (bmi < 40) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }

        sc.close();
    }
}
