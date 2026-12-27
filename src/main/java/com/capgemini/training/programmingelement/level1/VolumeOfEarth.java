package com.capgemini.training.programmingelement.level1;

/**
 * Calculates the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Shrinidhi
 * @since 24-12-2026
 */
public class VolumeOfEarth {
	public static void main(String[] args) {
		double radiusKm = 6378;
		double radiusMiles = radiusKm / 1.6;

		double volumeKm = (4.0 / 3) * Math.PI * radiusKm * radiusKm * radiusKm;
		double volumeMiles = (4.0 / 3) * Math.PI * radiusMiles * radiusMiles * radiusMiles;

		System.out.println(
				"The volume of earth in cubic kilometers is " + volumeKm + " and cubic miles is " + volumeMiles);
	}
}