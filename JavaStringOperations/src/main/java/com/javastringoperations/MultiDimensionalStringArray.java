package com.javastringoperations;

public class MultiDimensionalStringArray {
	public static void main(String[] args) {
		String[][] CountriesAndCities= {
				{"USA","New York","Los Angles","Chicago"},
				{"India","Mumbai","Delhi","Hyderabad"},
				{"Japan","Tokyo","Osaka","Kyoto"}
		};
		for(int i=0;i<CountriesAndCities.length;i++) {
			System.out.print("Country: "+CountriesAndCities[i][0]);
			System.out.print("\nCities: ");
			for(int j=1; j<CountriesAndCities[i].length;j++) {
				System.out.print(CountriesAndCities[i][j]+" ");
				
			}
			System.out.println("\n");
		}
	}
	

}
