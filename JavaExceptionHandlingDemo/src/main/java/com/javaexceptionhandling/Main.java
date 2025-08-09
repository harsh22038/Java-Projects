package com.javaexceptionhandling;

public class Main {
	public static void main(String[] args) {
		
		ExceptionHandlingExamples examples=new ExceptionHandlingExamples();
		System.out.println("\n--- Try-Catch-Finally-Demo ---");
		examples.demonstrateTryCatchFinally();
		
		
		System.out.println("\n--- Multiple Exception Types Demo ---");
		examples.demonstrateMultipleExceptions();
		
		System.out.println("\n--- Custom Exception ---");
		examples.demonstrateCustomException();
		
	}
	

}
