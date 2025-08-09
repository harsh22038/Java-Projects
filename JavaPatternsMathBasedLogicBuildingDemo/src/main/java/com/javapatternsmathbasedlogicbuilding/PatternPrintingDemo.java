package com.javapatternsmathbasedlogicbuilding;

public class PatternPrintingDemo {
	public void printStarTriangle(int n) {
		for(int i=1;i<=n;i++) {
			System.out.println("*".repeat(i));
		}
	}
	
	public void printNumberTriangle(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println(" ");
		}
	}
	
	public void printPyramid(int n) {
		for(int i=1;i<=n;i++) {
			System.out.print("  ".repeat(n-i));
			System.out.println("* ".repeat(2*i-1));
		}
	}
	
	public void printHexagon(int n) { 
		        for (int i = 1; i < n; i++) {
		            for (int j = 1; j < n - i - 1; j++)
		                System.out.print(" ");
		            for (int j = 1; j < n + 2 * i; j++)
		                System.out.print("*");
		            System.out.println();
		        }

		        for (int i = n - 2; i >= 0; i--) {
		            for (int j = 1; j < n - i - 1; j++)
		                System.out.print(" ");
		            for (int j = 1; j < n + 2 * i; j++)
		                System.out.print("*");
		            System.out.println();
		        }
	}

}
