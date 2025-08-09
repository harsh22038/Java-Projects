package com.javaexceptionhandling;
import java.util.Scanner;

public class PracticeExceptionProblems {
	//Create an Array of string named Fruits,here the user is supposed to add fruits.
	//But mistakenly the user adds the quantity of fruits here...
	//Write a function for the above then write a try-catch to suppress the above exception
	//And prompt the user to now enter the names of fruits he/she wants..
	//After this the function to take fruits from user
	//from console should execute again after the prompt
	// Method to take fruits input from user
	    public static String[] getFruitsFromUser(Scanner scanner, int numberOfFruits) throws Exception {
	        String[] fruits = new String[numberOfFruits];

	        for (int i = 0; i < numberOfFruits; i++) {
	            System.out.print("Enter fruit " + (i + 1) + ": ");
	            String input = scanner.nextLine();

	            //check if input is numeric
	            if (input.matches("\\d+")) {
	                throw new Exception("Numeric input detected instead of fruit name.");
	            }

	            fruits[i] = input;
	        }

	        return fruits;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String[] fruits = null;
	        int numberOfFruits = 3; // You can also take this from user if needed

	        try {
	            System.out.println("Please enter the names of " + numberOfFruits + " fruits:");
	            fruits = getFruitsFromUser(scanner, numberOfFruits);
	        } catch (Exception e) {
	            System.out.println("Oops! You entered numbers instead of fruit names.");
	            System.out.println("Please re-enter the correct fruit names.");

	            try {
	                // Retry after catching exception
	                fruits = getFruitsFromUser(scanner, numberOfFruits);
	            } catch (Exception ex) {
	                System.out.println("Please enter the names of the fruits...");
	                return;
	            }
	        }

	        // Display the fruits entered
	        System.out.println("\nYou entered the following fruits:");
	        for (String fruit : fruits) {
	            System.out.println(fruit);
	        }
	    }
	}



