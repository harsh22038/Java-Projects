package com.javapatternsmathbasedlogicbuilding;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		// TODO Auto-generated method stub
		MathLogicDemo math = new MathLogicDemo();
		PatternPrintingDemo pattern = new PatternPrintingDemo();
		ArrayTechniquesDemo arrayDemo = new ArrayTechniquesDemo();
		
		System.out.println("Sum of digits"+math.sumOfDigits(2345));
		System.out.println("Reverse of a number"+math.reverseNumber(7896));
		System.out.println("5th prime: "+math.nthPrime(5));
		
		System.out.println("\nStar Triangle Pattern:");
		pattern.printStarTriangle(5);
		
		System.out.println("\nNumber Triangle Pattern:");
		pattern.printNumberTriangle(5);
		
		System.out.println("\nPyramid Pattern:");
		pattern.printPyramid(5);
		
		System.out.println("\nDiamond Pattern:");
		pattern.printHexagon(4);
		
		int[] arr = {1,2,3,4,8,11};
		arrayDemo.twoSum(arr, 10);

	}

}
