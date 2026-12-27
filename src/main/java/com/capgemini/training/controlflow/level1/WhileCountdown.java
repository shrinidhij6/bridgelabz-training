package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a given integer to one using a while loop.
 *
 * @author Shrinidhi
 * @since 25-12-2026
 */
public class WhileCountdown {
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter start value:");
        
        int number = sc.nextInt();

        while (number >= 1) {
            System.out.println(number);
            number--;
        }

        sc.close();
    }
}
