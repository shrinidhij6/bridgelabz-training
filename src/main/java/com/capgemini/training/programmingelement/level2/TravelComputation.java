package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates total travel distance and time from user input.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class TravelComputation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter traveler name:");
		String name = sc.nextLine();

		System.out.println("Enter starting city:");
		String fromCity = sc.nextLine();

		System.out.println("Enter via city:");
		String viaCity = sc.nextLine();

		System.out.println("Enter destination city:");
		String toCity = sc.nextLine();

		System.out.println("Enter distance from start to via city (in miles):");
		double fromToViaMiles = sc.nextDouble();

		System.out.println("Enter time taken from start to via city (in minutes):");
		int timeFromToVia = sc.nextInt();

		System.out.println("Enter distance from via city to destination (in miles):");
		double viaToFinalCityMiles = sc.nextDouble();

		System.out.println("Enter time taken from via city to destination (in minutes):");
		int timeViaToFinalCity = sc.nextInt();

		double totalDistanceMiles = fromToViaMiles + viaToFinalCityMiles;
		int totalTimeMinutes = timeFromToVia + timeViaToFinalCity;

		System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity + " via "
				+ viaCity + " is " + totalDistanceMiles + " miles and the Total Time taken is " + totalTimeMinutes
				+ " minutes");

		sc.close();
	}
}
