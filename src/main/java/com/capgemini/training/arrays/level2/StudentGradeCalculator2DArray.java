package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates the percentage and grade of students using a 2D array.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class StudentGradeCalculator2DArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of students:");

        int numberOfStudents = sc.nextInt();

        double[][] marks = new double[numberOfStudents][3];
        double[] percentage = new double[numberOfStudents];
        String[] grade = new String[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("Enter Physics marks of student " + (i + 1) + ":");
            marks[i][0] = sc.nextDouble();

            System.out.println("Enter Chemistry marks of student " + (i + 1) + ":");
            marks[i][1] = sc.nextDouble();

            System.out.println("Enter Maths marks of student " + (i + 1) + ":");
            marks[i][2] = sc.nextDouble();

            if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0) {
                System.out.println("Invalid marks. Please enter the details again.");
                i--;
            }
        }

        for (int i = 0; i < numberOfStudents; i++) {
            double totalMarks = 0;

            for (int j = 0; j < marks[i].length; j++) {
                totalMarks += marks[i][j];
            }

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
            System.out.println("Physics marks: " + marks[i][0]);
            System.out.println("Chemistry marks: " + marks[i][1]);
            System.out.println("Maths marks: " + marks[i][2]);
            System.out.println("Percentage: " + percentage[i] + "%");
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}

