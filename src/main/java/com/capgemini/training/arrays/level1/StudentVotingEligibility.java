package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Checks if the student can vote.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class StudentVotingEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] age = new int[10];

        for (int i = 0; i < age.length; i++) {
            System.out.print("Enter the age of student " + (i + 1) + ": ");
            age[i] = sc.nextInt();
        }

        for (int i = 0; i < age.length; i++) {
            if (age[i] < 0) {
                System.out.println("Invalid age.");
            } else if (age[i] >= 18) {
                System.out.println("The student with the age " + age[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + age[i] + " cannot vote.");
            }
        }

        sc.close();
    }
}
