package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculates the average marks and grade of a student.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class StudentGrade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physicsMarks = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double mathsMarks = sc.nextDouble();

        int subjectCount = 3;
        double totalMarks = physicsMarks + chemistryMarks + mathsMarks;
        double averageMark = totalMarks / subjectCount;

        String grade;
        String remarks;

        if (averageMark >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.println("Average Mark: " + averageMark);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        sc.close();
    }
}
