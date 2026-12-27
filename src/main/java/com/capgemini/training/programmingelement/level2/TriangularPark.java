package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates the number of rounds needed to complete a fixed distance around a triangular park.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class TriangularPark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter side 1 in meters:");
        double side1 = sc.nextDouble();

        System.out.println("Enter side 2 in meters:");
        double side2 = sc.nextDouble();

        System.out.println("Enter side 3 in meters:");
        double side3 = sc.nextDouble();

        double perimeter = side1 + side2 + side3;
        double targetDistanceMeters = 5000.0;
        double rounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds
                + " to complete 5 km");

        sc.close();
    }
}
