package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates the percentage and grade of students.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class StudentGradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of students:");

        int numberOfStudents = sc.nextInt();

        double[] physics = new double[numberOfStudents];
        double[] chemistry = new double[numberOfStudents];
        double[] maths = new double[numberOfStudents];
        double[] percentage = new double[numberOfStudents];
        String[] grade = new String[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("Enter Physics marks of student " + (i + 1) + ":");
            physics[i] = sc.nextDouble();

            System.out.println("Enter Chemistry marks of student " + (i + 1) + ":");
            chemistry[i] = sc.nextDouble();

            System.out.println("Enter Maths marks of student " + (i + 1) + ":");
            maths[i] = sc.nextDouble();

            if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0) {
                System.out.println("Invalid marks. Please enter the details again.");
                i--;
            }
        }

        for (int i = 0; i < numberOfStudents; i++) {
            double totalMarks = physics[i] + chemistry[i] + maths[i];
            percentage[i] = totalMarks / 3;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics marks: " + physics[i]);
            System.out.println("Chemistry marks: " + chemistry[i]);
            System.out.println("Maths marks: " + maths[i]);
            System.out.println("Percentage: " + percentage[i] + "%");
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}
