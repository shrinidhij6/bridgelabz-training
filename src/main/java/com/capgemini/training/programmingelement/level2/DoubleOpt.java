package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluates arithmetic expressions to demonstrate operator precedence.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value for a:");
        double a = sc.nextDouble();

        System.out.println("Enter value for b:");
        double b = sc.nextDouble();

        System.out.println("Enter value for c:");
        double c = sc.nextDouble();

        double op1 = a + b * c;
        double op2 = a * b + c;
        double op3 = c + a / b;
        double op4 = a % b + c;

        System.out.println("The results of Double Operations are " + op1 + ", " + op2
                + ", " + op3 + ", and " + op4);

        sc.close();
    }
}
