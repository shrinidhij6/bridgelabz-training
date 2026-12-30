package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Calculates the mean height of 11 football players.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class HeightOfPlayers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] playerHeights = new double[11];

        for (int i = 0; i < playerHeights.length; i++) {
            System.out.print("Enter player " + (i + 1) + "'s height: ");
            playerHeights[i] = sc.nextDouble();
        }

        double sumOfElements = 0.0;
        int numberOfElements = 11;

        for (double height : playerHeights) {
            sumOfElements += height;
        }

        System.out.println("Mean height of the players: " + sumOfElements / numberOfElements);

        sc.close();
    }
}
