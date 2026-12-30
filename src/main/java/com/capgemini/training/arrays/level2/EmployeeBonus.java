package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Calculates employee bonuses and new salaries.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] salary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Enter salary of employee " + (i + 1) + ":");
            salary[i] = sc.nextDouble();

            System.out.println("Enter years of service of employee " + (i + 1) + ":");
            yearsOfService[i] = sc.nextDouble();

            if (salary[i] <= 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid input. Please enter the details again.");
                i--;
            }
        }

        for (int i = 0; i < 10; i++) {
            if (yearsOfService[i] >= 5) {
                bonus[i] = salary[i] * 0.05;
            } else if (yearsOfService[i] < 5) {
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        sc.close();
    }
}

