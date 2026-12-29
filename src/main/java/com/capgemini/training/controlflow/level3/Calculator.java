package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Performs basic arithmetic operations using switch-case.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");

        double first = sc.nextDouble();

        System.out.print("Enter second number: ");

        double second = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");

        String op = sc.next();

        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                System.out.println("Result: " + (first / second));
                break;
            default:
                System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
