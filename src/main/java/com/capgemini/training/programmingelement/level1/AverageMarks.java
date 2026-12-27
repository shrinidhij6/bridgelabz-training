package com.capgemini.training.programmingelement.level1;

/**
 * Calculates Sam's average percent mark in PCM.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class AverageMarks {
	public static void main(String[] args) {
		String name = "Sam";
		int mathMarks = 94;
		int physicsMarks = 95;
		int chemistryMarks = 96;
		int totalSubjects = 3;

		int averageMarks = (mathMarks + physicsMarks + chemistryMarks) / totalSubjects;

		System.out.println(name + "'s average mark in PCM is " + averageMarks);
	}
}