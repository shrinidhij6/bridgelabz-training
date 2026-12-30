package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among three friends.
 *
 * @author Shrinidhi
 * @since 26-12-2026
 */
public class YoungestTallestFriends {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter age of " + friends[i] + ":");
            ages[i] = sc.nextInt();

            System.out.println("Enter height of " + friends[i] + ":");
            heights[i] = sc.nextDouble();
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("Youngest friend: " + friends[youngestIndex]);
        System.out.println("Tallest friend: " + friends[tallestIndex]);

        sc.close();
    }
}
